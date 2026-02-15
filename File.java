// 156_3W6_A ***************************
package project;


public class File {
  private final int FILE_NUM;
  private String birthDate;

    public File() {
        this(0,"");
    }

    public File(int FILE_NUM, String birthDate) {
        this.FILE_NUM = FILE_NUM;
        this.birthDate = birthDate;
    }

    public int getFile_Num() {
        return FILE_NUM;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }
    
      @Override
    public String toString (){
        return String.format("Birth Date: %s\n"
                + "File Number: %d", getBirthDate(),getFile_Num());
    }
}
