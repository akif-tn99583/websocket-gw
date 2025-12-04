package com.technonext.centralizedwebsocketserver.model.entity.socketDbEntity;

import com.technonext.centralizedwebsocketserver.model.enums.socketTracingEnum.SocketTracingEnum;
import lombok.Data;
import org.springframework.data.cassandra.core.cql.PrimaryKeyType;
import org.springframework.data.cassandra.core.mapping.Column;
import org.springframework.data.cassandra.core.mapping.PrimaryKeyColumn;
import org.springframework.data.cassandra.core.mapping.Table;

import java.time.Instant;

@Data
@Table("socket_events")
public class SocketEvents {

    @Column("event_id")
    private String eventId;
    @PrimaryKeyColumn(name = "logged_at", ordinal = 2, type = PrimaryKeyType.CLUSTERED)
    private Instant loggedAt;
    @Column("event_type")
    private SocketTracingEnum eventType;
    @PrimaryKeyColumn(name = "session_id", ordinal = 1, type = PrimaryKeyType.PARTITIONED)
    private String sessionId;
    @Column("topic")
    private String topic;
    @Column("payload")
    private String payload;
    @Column("error_message")
    private String errorMessage;
}
