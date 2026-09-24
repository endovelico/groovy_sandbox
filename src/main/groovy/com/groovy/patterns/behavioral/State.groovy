package com.groovy.patterns.behavioral

interface State {
    void publish(DocumentWithState document)
    void review(DocumentWithState document)
}

class DraftState extends State {

    @Override
    void publish(DocumentWithState document) {
        println "Document submitted for review"
        document.setState(new ModerationState())
    }

    @Override
    void review(DocumentWithState document) {
        println "Draft cannot be reviewed yet"
    }
}

class ModerationState extends State {

    @Override
    void publish(DocumentWithState document) {
        println "Document is being reviewed"
    }

    @Override
    void review(DocumentWithState document) {
        println "Document approved"
        document.setState(new PublishedState())
    }
}

class PublishedState extends State {

    @Override
    void publish(DocumentWithState document) {
        println "Document is already published"
    }

    @Override
    void review(DocumentWithState document) {
        println "Published document does not need review"
    }
}

class DocumentWithState {

    private State state

    Document() {
        state = new DraftState()
    }

    void setState(State state) {
        this.state = state
    }

    void publish() {
        state.publish(this)
    }

    void review() {
        state.review(this)
    }
}

// Usage
def document = new DocumentWithState()

document.publish()
document.review()
document.publish()