class Cal{
	constructor(public width,public height){}
	
	getAra(width:number,height:number){
	let area = width*height
	return  area
	}
	
	getPerimeter(width:number,height:number){
	let area = 2*(width+height)
	return  area
	}
}
const cal = new Cal(0,0);
cal.getAra(4,4);
cal.getPerimeter(4,4);