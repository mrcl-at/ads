package at.mrcl.ads.api;

import at.mrcl.ads.api.database.Database;
import at.mrcl.ads.api.database.DatabaseType;
import org.jspecify.annotations.NullMarked;

@NullMarked
public interface API {
    int getMaxLines();

    DatabaseType getDatabaseType();
    Database getDatabase();
    void setDatabase(Database database);

    String getTimeline();
    QueueType getQueueType();

    Ad.Builder builder();
}
