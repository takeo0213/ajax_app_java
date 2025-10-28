package in.tech_camp.ajax_app_java.entity;

import java.sql.Timestamp;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Data
public class PostEntity {
  private Integer id;
  private String content;
  private Timestamp createdAt;
}
