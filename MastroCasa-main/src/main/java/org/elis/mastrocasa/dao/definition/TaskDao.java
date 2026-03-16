package org.elis.mastrocasa.dao.definition;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.elis.mastrocasa.enums.StatoTask;
import org.elis.mastrocasa.model.Task;

public interface TaskDao {


    Long insertTask(Task task) throws Exception;

    Optional<Task> getTaskById(Long id) throws Exception;

    List<Task> getAllByClienteId(Long idCliente, int offset, int maxLen) throws Exception;

    List<Task> getAllByTaskerID(Long idTasker, int offset, int maxLen) throws Exception;

    List<Task> getAllByClientIdAndStatoTask(Long id,StatoTask statoTask, int offset, int maxLen) throws Exception;	

    List<Task> getAllByClientIdAndDate(Long id, LocalDate data, int offset, int maxLen) throws Exception;	

    int getCountByClientId(Long idClient) throws Exception;
    
    int getCountByTaskerId(Long idTasker) throws Exception;
    
    //per il numero di task completate dal Professionista
    int countCompletedByTaskerId(Long idTasker) throws Exception;
    
    void updateStatoTaskByid(Long id, StatoTask statoTask) throws Exception;

    void deleteTask(Long id) throws Exception;
	
}
