package dto.api;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Jacksonized
@Data
@Builder
public class Lodger {
    @Expose(serialize = false)
    private final Integer id;

    @SerializedName("firstName")
    @Expose
    private final String firstName;

    @SerializedName("secondName")
    @Expose
    private final String secondName;

    @SerializedName("age")
    @Expose
    private final Integer age;

    @SerializedName("sex")
    @Expose
    private final String sex;

    public Lodger(Integer id, String firstName, String secondName, Integer age, String sex) {
        this.id = id;
        this.firstName = firstName != null ? firstName : "Tom";
        this.secondName = secondName != null ? secondName : "O'Nil";
        this.age = age != null ? age : 44;
        this.sex = sex != null ? sex : "MALE";
    }
}
