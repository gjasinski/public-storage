class Kolejka {
    private Object[] tablica;
    private int front, rear, rozmiar, pojemnosc;

    public Kolejka(int pojemnosc) {
        this.pojemnosc = pojemnosc;
        this.tablica = new Object[pojemnosc];
        this.front = this.rear = this.rozmiar = 0;
    }

    public boolean enqueue(Object x) {
        // TODO: Dodaj x na koniec (rear), przesuń rear = (rear + 1) % pojemnosc
        // Zwróć false jeśli pełna (rozmiar == pojemnosc)
        return false;
    }

    public Object dequeue() {
        // TODO: Usuń i zwróć element z przodu (front), przesuń front = (front + 1) % pojemnosc
        // Zwróć -1 jeśli pusta (rozmiar == 0)
        return -1;
    }

    public int size() { return rozmiar; }
    public boolean isEmpty() { return rozmiar == 0; }
    public boolean isFull() { return rozmiar == pojemnosc; }
}
