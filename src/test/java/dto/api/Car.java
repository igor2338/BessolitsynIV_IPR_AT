package dto.api;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Jacksonized
@Data
@Builder
public class Car {
    @SerializedName("engineType")
    @Expose
    private String engineType;

    @SerializedName("id")
    @Expose
    private Integer id;

    @SerializedName("mark")
    @Expose
    private String mark;

    @SerializedName("model")
    @Expose
    private String model;

    @SerializedName("price")
    @Expose
    private Double price;
}
