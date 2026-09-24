package com.groovy.patterns.behavioral

abstract class Template {

    final void generate() {
        prepare()
        process()
        finish()
    }

    void prepare() {
        println "Preparing..."
    }

    abstract void process()

    void finish() {
        println "Finished"
    }
}

class PdfTemplate extends Template {

    @Override
    void process() {
        println "Generating PDF"
    }
}

class HtmlTemplate extends Template {

    @Override
    void process() {
        println "Generating HTML"
    }
}

// Usage
def pdf = new PdfTemplate()
pdf.generate()

println "---"

def html = new HtmlTemplate()
html.generate()