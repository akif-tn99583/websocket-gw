package com.technonext.centralizedwebsocketserver.constants;

public final class KafkaTopics {

    private KafkaTopics() {}

    /**
     * Topics for Bidding domain (Trip Finder ↔ Bidding Service ↔ WebSocket Gateway)
     */
    public static final class Bidding {
        private Bidding() {}

        // Trip Finder -> Bidding Service (Commands)
        public static final String SESSION_CREATE = "ridesharing.bidding.session.create";
        public static final String SESSION_CANCEL = "ridesharing.bidding.session.cancel";
        public static final String SESSION_EXTEND = "ridesharing.bidding.session.extend";
        public static final String SESSION_ADD_DRIVERS = "ridesharing.bidding.session.add-drivers";

        // Bidding Service -> Trip Finder (Events)
        public static final String BIDDING_SESSION_EVENTS = "ridesharing.bidding.session.events";
        public static final String BIDDING_BID_EVENTS = "ridesharing.bidding.bid.events";
        public static final String BIDDING_ERROR_EVENTS = "ridesharing.bidding.error.events";

        // WebSocket Service -> Bidding Service (Commands)
        public static final String BID_ACTION = "ridesharing.bidding.bid.action";

        // Bidding Service -> WebSocket Service (Events)
        public static final String WEBSOCKET_SESSION_EVENTS = "ridesharing.websocket.session.events";
        public static final String WEBSOCKET_BID_EVENTS = "ridesharing.websocket.bid.events";
        public static final String WEBSOCKET_ERROR_EVENTS = "ridesharing.websocket.error.events";
    }

    /**
     * Topics for Driver Availability Engine (DAE)
     */
    public static final class DAE {
        private DAE() {}

        // DAE -> WebSocket Service (Events)
        public static final String DRIVER_ON_OFF_TOPIC = "driver-on-off-topic";
    }

    public static final class TripTracker {
        private TripTracker() {}

        //Trip Tracker Service -> WebSocket Service (Events)
        public static final String TRIP_TRACKER_STATUS_EVENTS = "ridesharing.trip.tracker.events.topic";
        //Location Receiver Service -> WebSocket Service (Events)
        public static final String TRIP_TRACKER_DRIVER_LOCATION_EVENTS = "ridesharing.websocket.trip.driver.location.events";
    }

    /**
     * Topics for Chat domain (WebSocket Service ↔ Chat Service)
     */
    public static final class Chat {
        private Chat() {}

        // WebSocket Service -> Chat Service (Commands)
        public static final String CHAT_MESSAGE_COMMAND = "chat.messages.receive.events";

        // Chat Service -> WebSocket Service (Events)
        public static final String CHAT_MESSAGE_EVENT = "chat.messages.sent.events";
    }
}