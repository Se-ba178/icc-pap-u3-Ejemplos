import threading

from hilo_proceso import HiloProceso

def main():
    print(f"Inicio: {threading.current_thread().name}")
    # runEjemplo1()
    runEjemplo2()


def runEjemplo1():
    print("Ejemplo 1")
    hilo = HiloProceso("P-A")
    hilo.start()
    print("Continua el hilo principal ")

def runEjemplo2():
    print("Ejemplo 2")
    hilo_a = HiloProceso("P-A")
    hilo_b = HiloProceso("P-B")
    hilo_a.start()
    hilo_b.start()
    

    



if __name__ == "__main__":
    main()