package org.example.authservice.response;

import lombok.*;
import org.example.authservice.models.Client;
import org.springframework.beans.BeanUtils;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientResponse {
    private Long id;
    private String telephone;
    private String adresse;
    private String ville;
    private String codePostal;
//    private String image;
    private String photo;

    public static ClientResponse fromEntity(Client client) {
        ClientResponse response = new ClientResponse();
        BeanUtils.copyProperties(client, response);
        return response;
    }
}
