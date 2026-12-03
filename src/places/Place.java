package places;

import java.util.UUID;

public abstract class Place {
    private final UUID id = UUID.randomUUID();

    @Override
    public final boolean equals(Object obj) {
        return obj instanceof Place place && id.equals(place.id);
    }

    @Override
    public final int hashCode() {
        return id.hashCode();
    }
}
