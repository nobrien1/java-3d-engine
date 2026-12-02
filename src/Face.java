import java.awt.Color;

public abstract class Face {
    private Color color;
    private Material material = new Material(0.75, 100);

    public Face() {
        color = Color.GRAY;
    }

    public Face(Color color) {
        this.color = color;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public Material getMaterial() {
        return material;
    }

    public void setMaterial(Material material) {
        this.material = material;
    }
}