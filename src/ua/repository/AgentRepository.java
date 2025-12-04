package ua.repository;

import ua.model.Agent;

public class AgentRepository extends GenericRepository<Agent> {
    public AgentRepository() {
        super(Agent::getPhone);
    }
}