/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nyp_project;

/**
 *
 * @author Mehmet
 */
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;

import javax.swing.JFormattedTextField.AbstractFormatter;

public class TarihFormatlama extends AbstractFormatter {
	private static final long serialVersionUID = -2683504242756385699L;
	private String tarihSekli = "dd.MM.yyyy";
    private SimpleDateFormat tarihFormati = new SimpleDateFormat(tarihSekli);

    @Override
    public Object stringToValue(String metin) throws ParseException {
        return tarihFormati.parseObject(metin);
    }

    @Override
    public String valueToString(Object tarih) throws ParseException {
        if (tarih != null) {
            Calendar cal = (Calendar) tarih;
            return tarihFormati.format(cal.getTime());
        }else {
        	return "";
        }
    }
}