import java.awt.Color;

class FlatShading implements ShadingModel {
    private RelativeFace face;
    private Point3D[] lights;
    private Vector3D[] normals;
    private Color color;

    public void setFace(RelativeFace[] faces, int index, Point3D[] lights) {
        face = faces[index];
        this.lights = lights;
        normals = face.getNormals();
        if(normals.length > 0) {
            color = PhongReflection.getColor(normals[0], face, lights);
        }
    }

    public Color getColor(Point3D point) {
        // If there are no normals (sphere), shade per pixel
        if(normals.length == 0) return PhongReflection.getColor(face.getNormal(point), face, lights);

        return color;
    }
}
