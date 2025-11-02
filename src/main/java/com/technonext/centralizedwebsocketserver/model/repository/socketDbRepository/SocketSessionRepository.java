package com.technonext.centralizedwebsocketserver.model.repository.socketDbRepository;

import com.technonext.centralizedwebsocketserver.model.entity.socketDbEntity.SocketSession;
import org.springframework.data.cassandra.repository.CassandraRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SocketSessionRepository extends CassandraRepository<SocketSession, String> {
    Optional<SocketSession> findByUserIdAndSessionId(String userId, String sessionId);
}