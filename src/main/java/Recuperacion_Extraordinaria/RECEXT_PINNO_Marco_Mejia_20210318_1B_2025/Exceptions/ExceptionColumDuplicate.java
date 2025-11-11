package Recuperacion_Extraordinaria.RECEXT_PINNO_Marco_Mejia_20210318_1B_2025.Exceptions;

import lombok.Getter;

public class ExceptionColumDuplicate extends RuntimeException {
    @Getter
    private String columnDuplicate;
    public ExceptionColumDuplicate(String message){super(message);}

  public ExceptionColumDuplicate(String message, String columnDuplicate){
      super(message);
      this.columnDuplicate = columnDuplicate;
  }
}
