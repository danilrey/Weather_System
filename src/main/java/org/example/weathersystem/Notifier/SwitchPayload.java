package org.example.weathersystem.Notifier;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class SwitchPayload {
    private String id;
    private boolean value;

    public SwitchPayload() {}

    public SwitchPayload(String id, boolean value) {
        this.id = id;
        this.value = value;
    }

}
