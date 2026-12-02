import java.awt.Color;

class PhongShading implements ShadingModel {
    private RelativeFace face;
    private Point3D[] lights;

    public void setFace(RelativeFace[] faces, int index, Point3D[] lights) {
        face = faces[index];
        this.lights = lights;
    }

    public Color getColor(Point3D point) {
        return PhongReflection.getColor(face.getNormal(point), face, lights);
    }
}
