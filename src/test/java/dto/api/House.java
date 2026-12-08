package dto.api;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class House {
    @Expose(serialize = false)
    private final Integer id;

    @SerializedName("floorCount")
    @Expose
    private final Integer floorCount;

    @SerializedName("price")
    @Expose
    private final Integer price;

    @SerializedName("parkingPlaces")
    @Expose
    private final List<ParkingPlace> parkingPlaces;

    @SerializedName("lodgers")
    @Expose
    private final List<Lodger> lodgers;

    public House(@JsonProperty("id") Integer id,
                 @JsonProperty("floorCount") Integer floorCount,
                 @JsonProperty("price") Integer price,
                 @JsonProperty("parkingPlaces") List<ParkingPlace> parkingPlaces,
                 @JsonProperty("lodgers") List<Lodger> lodgers) {
        this.id = id;
        this.floorCount = floorCount != null ? floorCount : 1;
        this.price = price != null ? price : 0;
        this.parkingPlaces = parkingPlaces != null
                ? List.copyOf(parkingPlaces)
                : List.of(ParkingPlace.builder().build());
        this.lodgers = lodgers != null
                ? List.copyOf(lodgers)
                : List.of(Lodger.builder().build());
    }
}
