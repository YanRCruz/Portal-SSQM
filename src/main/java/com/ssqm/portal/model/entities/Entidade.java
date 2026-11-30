package com.ssqm.portal.model.entities;

public abstract class Entidade {

    public final String id;

    protected Entidade(String id){
        this.id = id;
    }

    public final String getId(){
        return this.id;
    }

    public final boolean equals(Entidade entidade){
        if(this.equals(entidade)){
            return this.id.equals(entidade.getId());
        }else return false;
    } // ta certo??

    public final int hashCode(){
        return this.id.hashCode();
    }

}
