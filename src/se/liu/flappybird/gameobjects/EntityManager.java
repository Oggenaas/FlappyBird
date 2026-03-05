package se.liu.flappybird.gameobjects;

import java.awt.Graphics;
import java.util.ArrayList;
import java.util.List;

/**
 * Handels all game entitys
 * Handels update and rendering for objects
 */
public class EntityManager {
    private List<GameObject> entities;
    private List<GameObject> entitiesToAdd;
    private List<GameObject> entitiesToRemove;

    /**
     * Creates a new entity manager
     */
    public EntityManager() {
	entities = new ArrayList<>();
	entitiesToAdd = new ArrayList<>();
	entitiesToRemove = new ArrayList<>();
    }

    /**
     *Updates all entitys
     */
    public void update(double deltaTime) {
	entities.addAll(entitiesToAdd);
	entitiesToAdd.clear();


	for (GameObject entity : entities) {
	    entity.update( deltaTime);
	}


	entities.removeAll(entitiesToRemove);
	entitiesToRemove.clear();
    }

    /**
     * draws all entitys
     *
     * @param g Graphics object to draw on
     */
    public void render(Graphics g) {
	for (GameObject entity : entities) {
	    entity.render(g);
	}
    }

    /**
     * Adds a new entity
     *
     * @param entity Entity to add
     */
    public void addEntity(GameObject entity) {
	entitiesToAdd.add(entity);
    }

    /**
     * Mark a entity for deletion
     *
     * @param entity Entity to delete
     */
    public void removeEntity(GameObject entity) {
	entitiesToRemove.add(entity);
    }

    /**
     * Clears all entitys
     */
    public void clearAll() {
	entities.clear();
	entitiesToAdd.clear();
	entitiesToRemove.clear();
    }

    /**
     * Gets all entitys
     *
     * @return List with all entitys
     */
    public List<GameObject> getEntities() {
	return entities;
    }

    /**
     * Gets all entitys of specific type
     *
     * Using isInstance because we are only filtering and not choosing how the different objects should act.
     *
     * @param <T> Type of entity
     * @param clazz class of entity
     * @return List with all entitys of given class and type
     */
    public <T extends GameObject> List<T> getEntitiesByType(Class<T> clazz) {
	List<T> result = new ArrayList<>();
	for (GameObject e : entities) {
	    if (clazz.isInstance(e)) {
		result.add(clazz.cast(e));
	    }
	}
	return result;
    }
}