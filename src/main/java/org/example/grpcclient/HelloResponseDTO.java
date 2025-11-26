// HelloResponseDTO.java
package org.example.grpcclient;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class HelloResponseDTO {
    private String message;
}
