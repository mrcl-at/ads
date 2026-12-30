package at.mrcl.ads.api.database;

import org.jspecify.annotations.NullMarked;

@NullMarked
public interface Database {
    void connect() throws DatabaseException;
    void disconnect() throws DatabaseException;

    Repository getRepository();
}
