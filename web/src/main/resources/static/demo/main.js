require.config({
    baseUrl: "/",
    paths: {
        "rtmp-streamer": "/demo/rtmp-streamer.min"
    }
});
require(["rtmp-streamer"], function (RtmpStreamer) {

    var getUrl = function () {
        return document.getElementById('url').value;
    };

    var getName = function () {
        return document.getElementById('stream-name').value;
    };

    var streamer = new RtmpStreamer(document.getElementById('rtmp-streamer'));
    var player = new RtmpStreamer(document.getElementById('rtmp-player'));

    document.getElementById("play").addEventListener("click", function () {
        player.setScreenSize(500,400);
        player.play(getUrl(), getName());
    });

    document.getElementById("publish").addEventListener("click", function () {
        streamer.setScreenSize(500,400);
        streamer.publish(getUrl(), getName());
    });

    document.getElementById("streamer-disconnect").addEventListener("click", function () {
        streamer.disconnect();
        window.location.reload();
    });

    document.getElementById("player-disconnect").addEventListener("click", function () {
        player.disconnect();
        window.location.reload();
    });

});
