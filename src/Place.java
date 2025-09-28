public class Place {
    int[] placeArray;
    int placeX;
    int placeY;
    String placeString;
    Piece pieceAtPlace;

    public Place(int[] placeArray, Piece pieceAtPlace) {
        String[] abc = {"a", "b", "c", "d", "e", "f", "g", "h"};
        this.placeArray = placeArray;
        this.placeY = placeArray[1];
        this.placeX = placeArray[0];
        this.placeString = abc[placeX] + placeY;
        this.pieceAtPlace = pieceAtPlace;
    }

    public Place(int placeX, int placeY, Piece pieceAtPlace) {
        String[] abc = {"a", "b", "c", "d", "e", "f", "g", "h"};
        this.placeArray = new int[]{placeX, placeY};
        this.placeY = placeY;
        this.placeX = placeX;
        this.placeString = abc[placeX] + placeY;
        this.pieceAtPlace = pieceAtPlace;
    }

    // המרה של מחרוזת למיקום במערך
    public static int[] stringToArray(String place) {
        int placeX = 0, placeY = 0;
        String[] abc = {"a", "b", "c", "d", "e", "f", "g", "h"};
        char stringTarget = place.charAt(0);
        for (int i = 0; i < abc.length; i++) {
            if (stringTarget == (abc[i].toCharArray()[0])) {
                placeX = i;
                placeY = Integer.valueOf(String.valueOf(place.charAt(1)));
            }
        }
        return new int[]{placeX, placeY};
    }

    // פונקציה שמקבל מיקום ומחזירה האם הם על אותו אלכסון
    boolean onTheSameDiagonal(Place otherPlace) {
        return (placeX - otherPlace.placeX == placeY - otherPlace.placeY);
    }

    //  פונקציה שמחזירה את כמות המיקומים בין שתי מיקומים
    int distance(Place place) {
        if (!onTheSameDiagonal(place))
            return 0;
        return Math.abs(placeY - place.placeY) - 1;
    }

    Place[] distancePlaces(Place place) {
        if (!onTheSameDiagonal(place))
            return null;
        Place[] places = new Place[distance(place)];
        Place tempureryPlace = this;
        int[] add = new int[2];
        add[0] = (placeX - place.placeX) / Math.abs(placeX - place.placeX);
        add[1] = (placeY - place.placeY) / Math.abs(placeY - place.placeY);
        for (int i = 0; i < distance(place);i++){
            tempureryPlace = tempureryPlace.placeNear(add);
            places[i] = tempureryPlace;
        }
        return places;
    }

    Place placeNear(int addPlaceX, int addPlaceY) {
        return Main.area[placeX + addPlaceX][placeY + addPlaceY];
    }
    Place placeNear(int[] add) {
        return Main.area[placeX + add[0]][placeY + add[1]];
    }
    Place thePlaceBehind(Place place){
        int[] add = new int[2];
        add[0] = (placeX - place.placeX) / Math.abs(placeX - place.placeX);
        add[1] = (placeY - place.placeY) / Math.abs(placeY - place.placeY);
        return place.placeNear(add);
    }
}
