package bai1;


import lombok.*;
import lombok.experimental.FieldDefaults;

@Builder
@Setter @Getter @AllArgsConstructor @NoArgsConstructor
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Address {
    String city;
    String state;
    String country;
}
