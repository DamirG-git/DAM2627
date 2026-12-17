package org.dg.repository;

import org.dg.database.Connection;

public class ReservationRepo extends AbstractRepo{

    public ReservationRepo(){
        super(Connection.getInstance());
    }

    public ReservationRepo(Connection connection) {
        super(connection);
    }


}
