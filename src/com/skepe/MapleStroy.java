package com.skepe;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.*;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import javax.swing.ImageIcon;
import javax.swing.JFrame;



public class MapleStroy extends JFrame implements Runnable{

	@Override
	public void run() {

	}
	private PlayerLeftMove leftMove = new PlayerLeftMove();
	private PlayerRightMove rightMove = new PlayerRightMove();
	private PlayerJump jump = new PlayerJump();

	private Image screenImage;
	private Graphics screenGraphic;

	private Image background;
	private Image rusidBar;
	private Image phantom;
	private Image ui;

	private Image kaiserSkill =null;
	private Image phantomSkill = null;
	private Image hoyongSkill = null;

	private int playerX = 50;
	private int playerY = 500;
	private int moveSpeedSleepTime = 10;
	private int damageListCnt;

	private int getDamaged;

	private int rusidPaise1 = 300;
	private int rusidPaise2 = 1000;
	private int rusidPaise3 = 1300;
	private int rusidPaise4 = 1600;
	private int rusidPaise5 = 2000;



	private boolean rightFlag = false;
	private boolean leftFlag = false;
	private boolean jumpFlag = false;

	private boolean kaiserFlag = true;
	private boolean hoyongFlag = true;
	private boolean phantomFlag = true;
	private boolean pSkillLeft = false;

	private boolean isBackground2 = true;
	private boolean isBackground6 = false;

	private boolean rusidChange1 = false;
	private boolean rusidChange2 = false;
	private boolean rusidChange3 = false;

	private boolean keyFlag = false;

	private boolean getDamageFlag = false;

	private PhantomSkill pSkill = new PhantomSkill();

	private List<Mobs> mobsList = new CopyOnWriteArrayList<Mobs>();
	private List<Damage> damageList = new CopyOnWriteArrayList<Damage>();
	private List<GetDamage> getDamageList = new CopyOnWriteArrayList<GetDamage>();

	public Music loginMusic;
	public Music introMusic;
	public Music rusidPaise1Music;
	public Music rusidPaise2Music;

	public MapleStroy() {
		setTitle("메이플 스토리");
		setSize(585,440);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setResizable(false);
		setLocationRelativeTo(null);



		LoadingBackGround lo = new LoadingBackGround();
		lo.start();

		addMouseListener(new MouseAdapter() {


			@Override
			public void mouseClicked(MouseEvent e) {
				if(background.equals(new ImageIcon(Main.class.getResource("/images/login.gif")).getImage())) {
					
					setSize(Main.SCREEN_WIDTH,Main.SCREEN_HEIGHT);
					setLocationRelativeTo(null);
					keyFlag = true;
					background =  new ImageIcon(Main.class.getResource("/images/background2.gif")).getImage();
					phantom = new ImageIcon(Main.class.getResource("/images/phantomRight.png")).getImage();
					ui = new ImageIcon(Main.class.getResource("/images/ui.png")).getImage();
					
					loginMusic.close();
					introMusic = new Music("ClockTowerofNightmare.mp3", true);
					introMusic.start();
				}
			}
		});


		addKeyListener(new KeyAdapter() {

			@Override
			public void keyReleased(KeyEvent e) {
				int keycode = e.getKeyCode();


				if(keyFlag) {
					switch(keycode) {
					case KeyEvent.VK_RIGHT:

						rightMove.interrupt();
						rightMove = new PlayerRightMove();
						rightFlag = false;
						break;

					case KeyEvent.VK_LEFT:

						leftMove.interrupt();
						leftMove = new PlayerLeftMove();
						leftFlag = false;
						break;

					case KeyEvent.VK_SPACE:

						jump = new PlayerJump();
						jumpFlag = false;

						break;


					case KeyEvent.VK_D:

						phantomSkill = null;
						pSkill.interrupt();
						damageList = new CopyOnWriteArrayList<Damage>();
						damageListCnt =0;
						pSkill = new PhantomSkill();
						phantomFlag =true;

						break;

					}
				}
			}

			@Override
			public void keyPressed(KeyEvent e) {
				int keycode = e.getKeyCode();

				if(keyFlag) {
					switch(keycode) {
					case KeyEvent.VK_RIGHT:
						//System.out.println("플레이어 좌표 : " + playerX +" " + playerY);

						phantom = new ImageIcon(Main.class.getResource("/images/phantomRight.png")).getImage();
						pSkillLeft = false;

						if(!rightFlag) {
							rightMove.start();
							rightFlag = true;
						}

						break;

					case KeyEvent.VK_LEFT:
						phantom = new ImageIcon(Main.class.getResource("/images/phantomLeft.png")).getImage();
						pSkillLeft = true;

						if(!leftFlag) {
							leftMove.start();
							leftFlag = true;
						}

						break;

					case KeyEvent.VK_SPACE:

						if(!jumpFlag) {
							jump.start();
							//jumpFlag = true;
						}

						break;
					case KeyEvent.VK_Q:
						System.exit(0);
						break;

					case KeyEvent.VK_A:

						if(hoyongFlag) {
							HoyongSkill hoyong =  new HoyongSkill();
							hoyongFlag= false;
							hoyong.start();
						}

						break;

					case KeyEvent.VK_S:

						if(kaiserFlag) {
							KaiserSkill kaiser =  new KaiserSkill();
							kaiserFlag = false;
							kaiser.start();
						}

						break;

					case KeyEvent.VK_D:

						if(phantomFlag) {
							phantomFlag = false;
							pSkill.start();
						}
						break;

					case KeyEvent.VK_UP:
						//if(playerX >840 && playerX<880 && playerY >450 && playerY < 510)
						if(isBackground2) {
							isBackground2 = false;
							RusidBackgruond rusid = new RusidBackgruond();
							rusid.start();
							keyFlag = false;
							playerX = 50;
							playerY = 500;
						}

					}
				}
			}
		});




		setVisible(true);
		setFocusable(true);

	}

	//게임 시작 시 로딩, 로그인 화면
	class LoadingBackGround extends Thread{

		public LoadingBackGround() {

		}

		@Override
		public void run() {

			try {
				phantom = null;
				background = new ImageIcon(Main.class.getResource("/images/loading1.gif")).getImage();
				sleep(3550);
				background = new ImageIcon(Main.class.getResource("/images/loading2.png")).getImage();
				sleep(3650);
				background = new ImageIcon(Main.class.getResource("/images/login.gif")).getImage();
				loginMusic = new Music("Title.mp3",true);
				loginMusic.start();


			} catch (Exception e) {

			}

		}

	}

	class RusidBackgruond extends Thread{

		public RusidBackgruond() {
		}

		@Override
		public void run() {
			try {
				background = new ImageIcon(Main.class.getResource("/images/rusidStart.gif")).getImage();
				phantom = null;
				ui = null;

				sleep(7500);
				background = new ImageIcon(Main.class.getResource("/images/background6.gif")).getImage();
				introMusic.close();
				rusidPaise1Music = new Music("WierldForestIntheGirlsdream.mp3", true);
				rusidPaise1Music.start();

				//루시드 생성
				mobsMake();
				rusidChang rusid = new rusidChang();
				rusid.start();

				phantom = new ImageIcon(Main.class.getResource("/images/phantomRight.png")).getImage();
				ui = new ImageIcon(Main.class.getResource("/images/ui.png")).getImage();
				keyFlag = true;

			} catch (Exception e) {
			}
		}
	}

	class PlayerRightMove extends Thread{


		@Override
		public void run() {

			try {
				while(true) {
					playerX+=1;
					sleep(moveSpeedSleepTime);
				}
			} catch (Exception e) {

			}

		}

	}
	class PlayerLeftMove extends Thread{
		@Override
		public void run() {

			try {
				while(true) {
					playerX-=1;
					sleep(moveSpeedSleepTime);
				}
			} catch (Exception e) {
				System.out.println("");
			}

		}

	}

	class PlayerJump extends Thread{


		@Override
		public void run() {
			try {
				for(int up=0; up<50; up++) {
					playerY-=1;
					sleep(moveSpeedSleepTime);
				}
				for(int up=0; up<50; up++) {
					playerY+=1;
					sleep(moveSpeedSleepTime);
				}
			} catch (Exception e) {

			}
		}
	}

	class KaiserSkill extends Thread{

		@Override
		public void run() {
			try {
				kaiserSkill = new ImageIcon(Main.class.getResource("/images/카이저1.gif")).getImage();
				sleep(3500);
				kaiserSkill=null;
				kaiserFlag = true;

				A :
					while(true) {
						sleep(500);
						for(int i=0; i<8; i++ ) {
							for(Mobs m : mobsList) {

								Damage dg = new Damage(m.getX(),m.getY(),damageListCnt);
								dg.start();
								damageList.add(damageListCnt,dg);
								damageListCnt++;

								m.setDamageCnt(m.getDamageCnt()+1);

								sleep(200);
								if(damageListCnt >6) {
									damageList = new CopyOnWriteArrayList<Damage>();
									damageListCnt =0;;
									break A;
								}

							}
						}
					}

			} catch (Exception e) {

			}
		}
	}

	class HoyongSkill extends Thread{

		@Override
		public void run() {
			try {
				hoyongSkill = new ImageIcon(Main.class.getResource("/images/호영.gif")).getImage();

				sleep(5000);
				hoyongSkill = null;
				hoyongFlag = true;

				A :
					while(true) {
						sleep(500);
						for(int i=0; i<8; i++ ) {
							for(Mobs m : mobsList) {

								Damage dg = new Damage(m.getX(),m.getY(),damageListCnt);
								dg.start();
								damageList.add(damageListCnt,dg);
								damageListCnt++;

								m.setDamageCnt(m.getDamageCnt()+1);

								sleep(200);
								if(damageListCnt >6) {
									damageList = new CopyOnWriteArrayList<Damage>();
									damageListCnt =0;;
									break A;
								}

							}
						}
					}

			} catch (Exception e) {
			}
		}
	}

	class Damage extends Thread{
		private int x;
		private int y;
		private Image skin = new ImageIcon(Main.class.getResource("/images/pDamage.png")).getImage();
		private int cnt;



		public Damage(int x, int y, int cnt) {
			this.x = x;
			this.y = y+20-(40*cnt);
			this.cnt = cnt;
		}


		@Override
		public void run() {
			try {
				for(int i=0; i<70; i++) {
					y-=1;
					sleep(15);
				}

				skin =null;

			} catch (Exception e) {

			}

		}
		public int getX() {
			return x;
		}

		public void setX(int x) {
			this.x = x;
		}
		public int getY() {
			return y;
		}
		public void setY(int y) {
			this.y = y;
		}
		public Image getSkin() {
			return skin;
		}
		public void setSkin(Image skin) {
			this.skin = skin;
		}

		public int getCnt() {
			return cnt;
		}
		public void setCnt(int cnt) {
			this.cnt = cnt;
		}
	}

	class GetDamage extends Thread{
		private int x;
		private int y;
		private Image img = new ImageIcon(Main.class.getResource("/images/getDamage.png")).getImage();


		public GetDamage(int x, int y) {
			super();
			this.x = x-40;
			this.y = y-15;
		}

		@Override
		public void run() {
			try {
				for(int i=0; i<70; i++) {
					y-=1;
					sleep(15);
				}
			} catch (Exception e) {

			}

		}

		public int getX() {
			return x;
		}



		public void setX(int x) {
			this.x = x;
		}



		public int getY() {
			return y;
		}



		public void setY(int y) {
			this.y = y;
		}



		public Image getImg() {
			return img;
		}



		public void setImg(Image img) {
			this.img = img;
		}


	}

	//공격 맞을 시 뒤로 물러나게하는 클래스
	class NotStandMoveBack extends Thread{

		public NotStandMoveBack() {

		}

		@Override
		public void run() {
			try {
				for(int i=0; i<60; i++) {
					playerX-=1;
					sleep(2);
				}

			} catch (Exception e) {

			}

		}
	}

	//몬스터에게 직접 닿일 시 뒤로 돌아가도록 하는 클래스. 위치 체크는 draw메소드에서.
	class BackMoveGetDamage extends Thread{

		@Override
		public void run() {
			try {


				sleep(800);
				GetDamage gd = new GetDamage(playerX,playerY);
				gd.start();
				getDamageList.add(gd);

				NotStandMoveBack ns = new NotStandMoveBack();
				ns.start();

				getDamaged++;

				sleep(1200);
				getDamageList.remove(gd);
				getDamageFlag = false;



			} catch (Exception e) {

			}
		}
	}


	class PhantomSkill extends Thread{

		public PhantomSkill() {

		}

		@Override
		public void run() {
			try {


				while(!phantomFlag) {
					if(!pSkillLeft) {
						phantomSkill = new ImageIcon(Main.class.getResource("/images/pSkillRight.gif")).getImage();

						for(Mobs m : mobsList) {
							if(playerX-20 <=m.getX() && playerX+356 >= m.getX() 
									&& Math.abs(playerY - m.getY()) <=400 ) {
								//System.out.println("오른쪽 공격 범위 내에 몬스터가 존재합니다.");

								Damage dg = new Damage(m.getX(),m.getY(),damageListCnt);
								dg.start();
								damageList.add(damageListCnt,dg);
								damageListCnt++;
								m.setDamageCnt(m.getDamageCnt()+1);

								sleep(100);
								if(damageListCnt >3) {

									damageList = new CopyOnWriteArrayList<Damage>();
									damageListCnt =0;
								}
							}
						}

					}else {
						phantomSkill = new ImageIcon(Main.class.getResource("/images/pSkillLeft.gif")).getImage();	

						for(Mobs m : mobsList) {
							if(playerX-300 <=m.getX() && playerX-20 >= m.getX() 
									&& Math.abs(playerY - m.getY()) <=400 ) {
								//System.out.println("왼쪽 공격 범위 내에 몬스터가 존재합니다.");

								Damage dg = new Damage(m.getX(),m.getY(),damageListCnt);
								damageList.add(damageListCnt,dg);
								damageListCnt++;

								m.setDamageCnt(m.getDamageCnt()+1);

								sleep(100);
								if(damageListCnt >3) {
									damageList = new CopyOnWriteArrayList<Damage>();
									damageListCnt =0;

								}
							}
						}

					}

				}
				phantomSkill = null;

			} catch (Exception e) {
			}
		}
	}


	public void paint(Graphics g) {
		screenImage = createImage(Main.SCREEN_WIDTH,Main.SCREEN_HEIGHT);
		screenGraphic = screenImage.getGraphics();
		screenDraw(screenGraphic);

		g.drawImage(screenImage,0,0,null);
		repaint();
	}


	public void screenDraw(Graphics g) {

		paintComponents(g);

		g.drawImage(background,0,0,this);

		g.drawImage(rusidBar,300,20,this);
		g.drawImage(ui,10,635,this);
		g.drawImage(phantom,playerX, playerY,this);

		for(Mobs m : mobsList) {
			g.drawImage(m.getMob(), m.getX(), m.getY(), this);

			//			System.out.println("몬스터 좌표 : " + m.getX() + " " + m.getY());
			//			System.out.println("플레이어 좌표 : " + playerX + " " + playerY );
			if(!getDamageFlag && m.getX() <= playerX && m.getX() +400 >= playerX
					&& Math.abs(playerY - m.getY()) <= 350) {

				getDamageFlag = true;
				BackMoveGetDamage bm = new BackMoveGetDamage();
				bm.start();
			}

		}


		if(kaiserSkill !=null)
			g.drawImage(kaiserSkill,5,30,this);
		if(hoyongSkill !=null)
			g.drawImage(hoyongSkill,5,30, this);

		if(phantomSkill != null) {
			if(!pSkillLeft) {
				phantomSkill = new ImageIcon(Main.class.getResource("/images/pSkillRight.gif")).getImage();	
				g.drawImage(phantomSkill,playerX-20, playerY-20,this);
			}
			else {
				phantomSkill = new ImageIcon(Main.class.getResource("/images/pSkillLeft.gif")).getImage();	
				g.drawImage(phantomSkill,playerX-300, playerY-20,this);
			}
		}


		for(GetDamage gd : getDamageList) {
			g.drawImage(gd.getImg(),gd.getX(),gd.getY(),this);
		}

		for(Damage d : damageList) {
			g.drawImage(d.getSkin(),d.getX(), d.getY(), this);
		}

		this.repaint();
	}

	public void mobsMake() {

		Mobs mob = new Mobs(400, 200 , new ImageIcon(Main.class.getResource("/images/1.gif")).getImage(),0);
		mobsList.add(mob);
	}

	//루시드의 페이즈 체인지
	class rusidChang extends Thread{
		public rusidChang() {

		}


		@Override
		public void run() {
			try {
				A :
					while(true) {
						for(Mobs m : mobsList) {

							if(m.getDamageCnt()<rusidPaise1) {
								rusidBar = new ImageIcon(Main.class.getResource("/images/rusidBar1.png")).getImage();

								//1페이즈의 공격
								while(true) {
									sleep(800);
									GetDamage gd = new GetDamage(playerX,playerY);
									gd.start();
									getDamageList.add(gd);

									NotStandMoveBack ns = new NotStandMoveBack();
									ns.start();

									getDamaged++;

									sleep(1200);
									getDamageList.remove(gd);

									if(m.getDamageCnt()>=rusidPaise1)
										break;

								}
							}

							//2페이즈
							if(m.getDamageCnt()>=rusidPaise1 && !rusidChange1) {
								rusidChange1 = true;
								m.setMob(new ImageIcon(Main.class.getResource("/images/2.gif")).getImage());
								m.setY(60);
								sleep(3500);
								m.setMob(new ImageIcon(Main.class.getResource("/images/5.gif")).getImage());

								rusidBar = new ImageIcon(Main.class.getResource("/images/rusidBar2.png")).getImage();

								//노래 변경
								rusidPaise1Music.close();
								rusidPaise2Music = new Music("BrokenDream.mp3",true);
								rusidPaise2Music.start();

								m.setX(500);
								m.setY(200);

								sleep(1000);
								while(m.getDamageCnt()<=rusidPaise2) {
									int r1 = (int)(Math.random()*900 +50);
									int r2 = (int)(Math.random()*160 +60);
									while(true) {

										if(m.getX() > r1) {
											m.setX(m.getX()-1);
											sleep(5);
										}else if(m.getX() < r1) {
											m.setX(m.getX()+1);
											sleep(5);
										}

										if(m.getY() > r2) {
											m.setY(m.getY()-1);
											sleep(5);
										}else if(m.getY() < r2) {
											m.setY(m.getY()+1);
											sleep(5);
										}

										if(m.getX() ==r1 && m.getY() == r2) {
											sleep(500);
											break;
										}

									}
								}
							}

							if(m.getDamageCnt() >= rusidPaise2 && !rusidChange2 && rusidChange1) {
								rusidChange2 = true;
								m.setMob(null);
								sleep(1000);
								m.setMob(new ImageIcon(Main.class.getResource("/images/6.gif")).getImage());

								new ImageIcon(Main.class.getResource("/images/rusidBar3.png")).getImage();

								m.setX(400);
								m.setY(150);

							}

							if(m.getDamageCnt()>=rusidPaise3 && m.getDamageCnt() <rusidPaise4)
								rusidBar = new ImageIcon(Main.class.getResource("/images/rusidBar4.png")).getImage();


							if(m.getDamageCnt()>=rusidPaise4 && m.getDamageCnt() <rusidPaise5)
								rusidBar = new ImageIcon(Main.class.getResource("/images/rusidBar5.png")).getImage();


							if(m.getDamageCnt() >=rusidPaise5 && !rusidChange3 && rusidChange2) {
								rusidChange3 = true;
								m.setMob(null);
								sleep(1000);

								m.setMob(new ImageIcon(Main.class.getResource("/images/rusidDead.gif")).getImage());
								m.setX(250);
								m.setY(150);

								sleep(4200);
								mobsList.remove(m);
								rusidBar = null;

								break A;
							}

						}
					}
			} catch (Exception e) {

			}
		}
	}

	class Mobs {
		private int x;
		private int y;
		private Image mob;
		int damageCnt;


		public Mobs() {

		}

		public Mobs(int x, int y, Image mob, int damageCnt) {
			this.x = x;
			this.y = y;
			this.mob = mob;
			this.damageCnt = damageCnt;
		}

		public int getX() {
			return x;
		}

		public void setX(int x) {
			this.x = x;
		}

		public int getY() {
			return y;
		}

		public void setY(int y) {
			this.y = y;
		}



		public int getDamageCnt() {
			return damageCnt;
		}

		public void setDamageCnt(int damageCnt) {
			this.damageCnt = damageCnt;
		}

		@Override
		public String toString() {
			return "Mobs [x=" + x + ", y=" + y + ", ]";
		}

		public Image getMob() {
			return mob;
		}

		public void setMob(Image mob) {
			this.mob = mob;
		}



	}

}

//System.out.println("스킬 X 범위 : " + (playerX-20) + " ~ " + (playerX+356));
//System.out.println("스킬 Y 범위 : " + (playerY-20) + " ~ " + (playerY-20-131));
//System.out.println("-------------------------------------");
//System.out.println("몬스터 X 위치 : " + m.getX());
//System.out.println("몬스터 Y 위치 : " + m.getY());
//System.out.println("-------------------------------------");


//if(!getDamageFlag && m.getX() >= playerX && m.getX() +400 <= playerX
//&& m.getY() >=playerY && m.getY()-450 <=playerY) {
//getDamageFlag = true;
//BackMoveGetDamage bm = new BackMoveGetDamage();
//bm.start();
//}
