class ParkingSystem {
    int bigParkingAvaliableSapce;
    int mediumParkingAvaliableSapce;
    int smallParkingAvaliableSapce;

    int bigParkingOccupiedCount;
    int mediumParkingOccupiedCount;
    int smallParkingOccupiedCount;


    public ParkingSystem(int big, int medium, int small) 
    {
        this.bigParkingAvaliableSapce = big ;
        this.mediumParkingAvaliableSapce = medium;
        this.smallParkingAvaliableSapce = small;


    }
    
    public boolean addCar(int carType) 
    {
        if(carType==1 && bigParkingOccupiedCount!=bigParkingAvaliableSapce)
        {
            bigParkingOccupiedCount++;
            return true;
        }

        else if(carType==2 && mediumParkingOccupiedCount!=mediumParkingAvaliableSapce)
        {
            mediumParkingOccupiedCount++;
            return true;
        }

        else if(carType==3 && smallParkingOccupiedCount!=smallParkingAvaliableSapce)
        {
            smallParkingOccupiedCount++;
            return true;
        }
        
        return false;
    }
}

/**
 * Your ParkingSystem object will be instantiated and called as such:
 * ParkingSystem obj = new ParkingSystem(big, medium, small);
 * boolean param_1 = obj.addCar(carType);
 */