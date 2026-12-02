import java.awt.Color;

class OriginalShading implements ShadingModel {
    private RelativeFace[] faces;
    private int index;
    private Point3D[] lights;

    public void setFace(RelativeFace[] faces, int index, Point3D[] lights) {
        this.faces = faces;
        this.index = index;
        this.lights = lights;
    }

    public Color getColor(Point3D point) {
        RelativeFace face = faces[index];
        double lightMod = 0.1;
        for(int k = 0; k < lights.length; k++) {
            Point3D relativePoint = lights[k];
            Vector3D line = new Vector3D(relativePoint, relativePoint.x - point.x, relativePoint.y - point.y, relativePoint.z - point.z);
            double angle = face.getIntersectionAngle(line);
            double idk;
            if(angle <= 90) {
                idk = 1 - angle / 90 * .9;
            } else {
                continue;
            }
            boolean blocked = false;
            for(int l = 0; l < faces.length; l++) {
                if(l == index) continue;
                if(faces[l].isBetween(point, relativePoint)) {
                    blocked = true;
                    break;
                }
            }
            if(blocked) continue;
            lightMod += idk;
            if(lightMod >= 1) {
                lightMod = 1;
                break;
            }
        }
        Color color = face.getColor();
        int r = (int) (color.getRed() * lightMod);
        int g = (int) (color.getGreen() * lightMod);
        int b = (int) (color.getBlue() * lightMod);
        return new Color(r, g, b);
    }
}
