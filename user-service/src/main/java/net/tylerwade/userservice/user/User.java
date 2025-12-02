package net.tylerwade.userservice.user;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class User {

	@Id
	private String id;

	private String username;
	private String email;
	private String firstName;
	private String lastName;
	private Guild guild;

	private LocalDateTime refreshedAt;

	private LocalDateTime createdAt;

	public enum Guild {
		RED,
		BLUE,
		YELLOW
	}

}