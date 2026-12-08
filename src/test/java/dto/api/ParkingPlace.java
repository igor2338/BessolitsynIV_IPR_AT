package dto.api;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Jacksonized
@Data
@Builder
public class ParkingPlace {
    @Expose(serialize = false)
    private final Integer id;

    @SerializedName("isWarm")
    @Expose
    private final Boolean isWarm;

    @SerializedName("isCovered")
    @Expose
    private final Boolean isCovered;

    @SerializedName("placesCount")
    @Expose
    private final Integer placesCount;

    public ParkingPlace(Integer id, Boolean isWarm, Boolean isCovered, Integer placesCount) {
        this.id = id;
        this.isWarm = isWarm != null ? isWarm : true;
        this.isCovered = isCovered != null ? isCovered : false;
        this.placesCount = placesCount != null ? placesCount : 1;
    }
}
