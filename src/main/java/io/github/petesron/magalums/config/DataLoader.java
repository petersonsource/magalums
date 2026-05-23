package io.github.petesron.magalums.config;

import io.github.petesron.magalums.config.repository.ChannelRepository;
import io.github.petesron.magalums.config.repository.StatusRepository;
import io.github.petesron.magalums.entity.Channel;
import io.github.petesron.magalums.entity.Status;
import jdk.jshell.Snippet;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
public class DataLoader implements CommandLineRunner {

    private final ChannelRepository channelRepository;
    private final StatusRepository statusRepository;


    public DataLoader(ChannelRepository channelRepository, StatusRepository statusRepository) {
        this.channelRepository = channelRepository;
        this.statusRepository = statusRepository;

    }

    @Override
    public void run(String... args) throws Exception {

        Arrays.stream(Channel.Values.values())
                .map(Channel.Values::toChannel)
                .forEach( channelRepository::save);


        Arrays.stream(Status.Values.values())
                .map(Status.Values::toStatus)
                .forEach(statusRepository::save);

    }
}
