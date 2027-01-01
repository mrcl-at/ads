package at.mrcl.ads.paper;

import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import lombok.AllArgsConstructor;

import java.util.function.Consumer;

@AllArgsConstructor
public class AdScheduler implements Consumer<ScheduledTask> {

    private final AdsPlugin plugin;

    @Override
    public void accept(ScheduledTask task) {

    }
}
