import java.util.List;

public class GeradorXML {

     public String gerar(List<Campo> campos) {
         StringBuilder xml = new StringBuilder();
         xml.append("<dados>\n");

         for(Campo campo : campos) {
                     xml.append("<nome>")
                             .append(campo.getNome())
                             .append("</nome>\n")
                             .append("<valor>")
                             .append(campo.getValor())
                             .append("</valor>\n")
                             .append("<tipo>")
                             .append(campo.getTipo())
                             .append("</tipo>\n");

         }

         xml.append("</dados>");

         return xml.toString();
     }
}
