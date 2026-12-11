import threading
import time


class HiloProceso(threading.Thread):

    def __init__(self, nombre):
        self.nombre = nombre
        super().__init__(name=nombre)

    def run(self):
        for i in range(1,6):
            print(f"{self.name} ejecuta paso {i}") 
            time.sleep(0.3)
