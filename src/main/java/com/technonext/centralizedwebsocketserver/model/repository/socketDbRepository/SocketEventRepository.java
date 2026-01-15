package com.technonext.centralizedwebsocketserver.model.repository.socketDbRepository;

import com.technonext.centralizedwebsocketserver.model.entity.socketDbEntity.SocketEvents;
import org.springframework.data.cassandra.repository.CassandraRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SocketEventRepository extends CassandraRepository<SocketEvents, String> {
}
