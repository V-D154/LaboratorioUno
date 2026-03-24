    public class PabellonCirugia {

        private int numero;
        private String especialidad;
        private Estado estado;

        public PabellonCirugia( int num, String especialidad){

            this.numero=num;
            this.especialidad=especialidad;
            this.estado=Estado.DISPONIBLE;

        }



        public int getNumero(){


            return numero;
        }

        public String getEspecialidad(){


            return especialidad;
        }


        public Estado getEstado(){

           return estado;

        }


        public void setEstado(Estado estado ){

            this.estado=estado;



        }

        public String toString(){


        return  numero + ",  " + especialidad + ", " + estado;

       }

        //public boolean equals( Object otro ){



       // }


    }