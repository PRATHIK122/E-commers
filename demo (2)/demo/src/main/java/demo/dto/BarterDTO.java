package demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BarterDTO {

    private Long id;
    private Long productOfferedId;
    private Long productRequestedId;
    private String status;

}