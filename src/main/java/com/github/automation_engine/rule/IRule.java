package com.github.automation_engine.rule;

import com.github.automation_engine.event.Event;

public interface IRule {
    boolean matches(Event event);
    void execute(Event event);
}
