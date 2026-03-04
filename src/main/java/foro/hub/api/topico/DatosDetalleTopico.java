package foro.hub.api.topico;

public record DatosDetalleTopico(
        Long id,
        String titulo,
        String mesnaje,
        String curso
) {
    public DatosDetalleTopico(Topico topico){
        this(topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getCurso());
    }
}
