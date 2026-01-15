package com.technonext.centralizedwebsocketserver.model.entity.socketDbEntity;

import lombok.Data;
import org.springframework.data.cassandra.core.mapping.Column;
import org.springframework.data.cassandra.core.mapping.PrimaryKey;
import org.springframework.data.cassandra.core.mapping.Table;

import java.time.Instant;

@Data
@Table("socket_sessions")
public class SocketSession {

    @PrimaryKey
    @Column("session_id")
    private String sessionId;
    @Column("user_id")
    private String userId;
    //    private String serviceInstanceId;
    @Column("connected_at")
    private Instant connectedAt;
    @Column("last_active_at")
    private Instant lastActiveAt;
    @Column("ip_address")
    private String ipAddress;
    @Column("device_info")
    private String deviceInfo;
    @Column("is_alive")
    private Boolean isAlive;
    @Column("user_type")
    private String userType;

}
