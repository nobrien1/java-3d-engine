import java.awt.Color;

interface ShadingModel {
    public void setFace(RelativeFace[] faces, int index, Point3D[] lights);
    public Color getColor(Point3D point);
}
