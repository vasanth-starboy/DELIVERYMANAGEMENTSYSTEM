package com.wipro.dms.service;

import java.util.*;
import com.wipro.dms.entity.*;
import com.wipro.dms.util.*;

public class DeliveryService {

    private ArrayList<DeliveryAgent> agents;
    private ArrayList<DeliveryOrder> deliveries;
    private ArrayList<DeliveryUpdate> updates;

    public DeliveryService(ArrayList<DeliveryAgent> agents,
                           ArrayList<DeliveryOrder> deliveries,
                           ArrayList<DeliveryUpdate> updates) {
        this.agents = agents;
        this.deliveries = deliveries;
        this.updates = updates;
    }

  
    public DeliveryAgent findAgent(String agentId) throws AgentNotFoundException {
        for (DeliveryAgent a : agents) {
            if (a.getAgentId().equals(agentId))
                return a;
        }
        throw new AgentNotFoundException("Agent not found");
    }

    
    public void assignDelivery(String deliveryId, String agentId)
            throws AgentNotFoundException {

        DeliveryAgent agent = findAgent(agentId);

        if (!agent.isActive()) {
            throw new AgentNotFoundException("Agent inactive");
        }

        deliveries.add(new DeliveryOrder(deliveryId, agentId, "ASSIGNED"));
        System.out.println("Delivery assigned to agent " + agentId);
    }

   
    public DeliveryOrder findDelivery(String deliveryId)
            throws DeliveryNotFoundException {

        for (DeliveryOrder d : deliveries) {
            if (d.getDeliveryId().equals(deliveryId))
                return d;
        }
        throw new DeliveryNotFoundException("Delivery not found");
    }

  
    public void updateDeliveryStatus(String deliveryId, String status)
            throws DeliveryNotFoundException {

        DeliveryOrder d = findDelivery(deliveryId);
        d.setStatus(status);
    }

    
    public void addDeliveryUpdate(String deliveryId, String date, String notes)
            throws DeliveryNotFoundException, DeliveryOperationException {

        if (notes == null || notes.isEmpty())
            throw new DeliveryOperationException("Notes cannot be empty");

        findDelivery(deliveryId);

        String updateId = "U" + (updates.size() + 1);
        updates.add(new DeliveryUpdate(updateId, deliveryId, date, notes));
    }

    
    public ArrayList<DeliveryUpdate> getDeliveryHistory(String deliveryId)
            throws DeliveryNotFoundException {

        findDelivery(deliveryId);

        ArrayList<DeliveryUpdate> result = new ArrayList<>();
        for (DeliveryUpdate u : updates) {
            if (u.getDeliveryId().equals(deliveryId))
                result.add(u);
        }
        return result;
    }

    
    public void displayAgentDeliveries(String agentId) {
        for (DeliveryOrder d : deliveries) {
            if (d.getAgentId().equals(agentId)) {
                System.out.println(d.getDeliveryId() + " - " + d.getStatus());
            }
        }
    }

    
    public void displayAllDeliveries() {
        for (DeliveryOrder d : deliveries) {
            System.out.println(d.getDeliveryId() + " - " + d.getStatus());
        }
    }
}
