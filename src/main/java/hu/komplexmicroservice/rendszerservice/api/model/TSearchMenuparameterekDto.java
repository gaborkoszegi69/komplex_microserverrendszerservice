package hu.komplexmicroservice.rendszerservice.api.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * TSearchMenuparameterekDto
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-26T18:20:09.809915324+02:00[Europe/Budapest]")
public class TSearchMenuparameterekDto {

  @JsonProperty("menu_id")
  private Object menuId = null;

  public TSearchMenuparameterekDto menuId(Object menuId) {
    this.menuId = menuId;
    return this;
  }

  /**
   * Get menuId
   * @return menuId
  */
  
  @Schema(name = "menu_id", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  public Object getMenuId() {
    return menuId;
  }

  public void setMenuId(Object menuId) {
    this.menuId = menuId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TSearchMenuparameterekDto tsearchMenuparameterekDto = (TSearchMenuparameterekDto) o;
    return Objects.equals(this.menuId, tsearchMenuparameterekDto.menuId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(menuId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TSearchMenuparameterekDto {\n");
    sb.append("    menuId: ").append(toIndentedString(menuId)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

