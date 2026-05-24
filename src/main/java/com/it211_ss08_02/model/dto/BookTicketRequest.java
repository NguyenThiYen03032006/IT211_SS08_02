package com.it211_ss08_02.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookTicketRequest {

    @NotBlank(message = "flightNumber không được để trống")
    private String flightNumber;

    @NotBlank(message = "passengerName không được để trống")
    private String passengerName;
}
