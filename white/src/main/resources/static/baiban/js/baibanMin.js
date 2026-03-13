/**
 * socket 相关
 */
var stompClient2 = null;
var topicName2 = null;
var messageArea2 = document.querySelector('#main-canvas');
function data_connect(event) {
    topicName2 = document.querySelector('#topicName2').value.trim();

    var socket = new SockJS('/ds');
    stompClient2 = Stomp.over(socket);

    dataShowMessage();
}

//发送
function dataSendMessage(data, event) {
    if (stompClient2 != null) {
        var whiteMessage = {
            content: data
        };
        stompClient2.send("/white.sendMessage/" + topicName2, {}, JSON.stringify(whiteMessage));
    }
}
//订阅
function dataShowMessage() {
    stompClient2.connect({}, data_onConnected, data_onError);
}

function data_onConnected() {
    // 订阅主题
    stompClient2.subscribe('/topic-data/public/' + topicName2, data_onMessageReceived);
}

function data_onMessageReceived(response) {

    const repObj = JSON.parse(response.body);
    if (repObj.content != null) {
        Page.initData = repObj.content;

        DocManager.currentDoc.addPage(1+1);
        renderJson(DocManager.currentDoc.getPage(1+1).getData());

    }

}

function data_onError(error) {
    messageArea2.textContent = 'Could not connect to WebSocket server. Please refresh this page to try again!';
    messageArea2.style.color = 'red';
}