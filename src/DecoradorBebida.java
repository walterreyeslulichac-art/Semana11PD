public abstract class DecoradorBebida implements Bebida {
    protected Bebida bebida;

    public ComplementoDecorador(Bebida bebida){
        this.bebida=bebida;
    }
}
