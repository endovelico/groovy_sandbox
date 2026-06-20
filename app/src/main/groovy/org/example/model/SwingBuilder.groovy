package org.example.model

import javax.swing.ImageIcon

class SwingBuilder {

    def base = 'http://chart.apis.google.com/chart?'

    def params = [cht: 'pt3', chs:'250x100', chd:'t:60,40', chl:'Hello|World']

    String qs = params.collect { k, v -> "$k=$v"}.join('&')

    /*
    SwingBuilder.edt {
        frame(title:'Hello, Chart!', pack: true,
                visible:true, defaultCloseOperation:WC.EXIT_ON_CLOSE) {
            label(icon:new ImageIcon("$base$qs".toURL()),
                    constraints:BL.CENTER)
        }
    }

    protected static @interface ed  t {}*/
}
