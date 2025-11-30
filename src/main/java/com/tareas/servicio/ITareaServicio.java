package com.tareas.servicio;

import com.tareas.modelo.Tarea;

import java.util.List;

public interface ITareaServicio {
    public List<Tarea> listarTareas();
    public Tarea buscarTareaPorId(Long id);
    public void guardarTarea(Tarea tarea);
    public void eliminarTarea(Tarea tarea);
}
