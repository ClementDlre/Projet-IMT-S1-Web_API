package com.imt.joueur.service;

public class PlayerServiceTest {
/**
    @Mock
    private PlayerDao playerDaoMock;

    @InjectMocks
    private PlayerService playerServiceMock;

    private Player player;
    private Player player2;
    private UUID id;
    List<Integer> monsters;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        String name1 = "test1";
        String name2 = "test2";

        monsters = new ArrayList<Integer>();
        monsters.add(1);
        monsters.add(2);

        player = new Player(name1);
        player2 = new Player(name2);
        id = player.getId();
    }

    @Test
    void testGetPlayerById(){
        when(playerDaoMock.findById(id)).thenReturn(Optional.of(player));
        assertEquals(playerServiceMock.getPlayerByUUID(id),Optional.of(player));
    }

    @Test
    void testGetAllPlayer(){
        List<Player> players = new ArrayList<Player>();
        players.add(player);
        players.add(player2);

        when(playerDaoMock.findAll()).thenReturn(players);
        assertEquals(playerServiceMock.getAllPlayer(),players);
    }

    @Test
    void testGetPlayerLevelByUUID(){
        when(playerDaoMock.findById(id)).thenReturn(Optional.of(player));
        assertEquals(playerServiceMock.getPlayerLevelByUUID(id),5);
    }

    @Test
    void testGetPlayerMonsters() throws IOException {
        when(playerDaoMock.findById(id)).thenReturn(Optional.of(player));
        assertEquals(playerServiceMock.getPlayerMonsters(id),monsters);
    }

    @Test
    void testCreatePlayer(){

        String name = "test1";

        when(playerDaoMock.save(any(Player.class))).thenReturn(player);

        Player result = playerServiceMock.createPlayer(name);

        assertNotNull(result);
        assertEquals(name, result.getName());

        verify(playerDaoMock, times(1)).save(any(Player.class));
    }

    @Test
    void testUpdatePlayerXp(){
        when(playerDaoMock.findById(id)).thenReturn(Optional.of(player));
        when(playerDaoMock.save(any(Player.class))).thenReturn(player);

        Player updatedPlayer = playerServiceMock.updatePlayerXp(id, 100);

        assertNotNull(updatedPlayer);
        assertEquals(6, updatedPlayer.getLevel());
        assertTrue(updatedPlayer.getXp() < updatedPlayer.getMaxXp());

        verify(playerDaoMock, times(1)).findById(id);
        verify(playerDaoMock, times(1)).save(any(Player.class));
    }

    @Test
    void testUpdatePlayerXp_PlayerNotFound() {
        when(playerDaoMock.findById(id)).thenReturn(Optional.empty());

        Exception exception = assertThrows(NoSuchElementException.class, () -> {
            playerServiceMock.updatePlayerXp(id, 50.0);
        });

        assertEquals("No value present", exception.getMessage());
        verify(playerDaoMock, times(1)).findById(id);
        verify(playerDaoMock, never()).save(any(Player.class));
    }

    @Test
    void testDeletePlayerMonster() {
        when(playerDaoMock.findById(id)).thenReturn(Optional.of(player));

        playerServiceMock.deletePlayerMonster(id, 20);

        assertFalse(player.getMonsters().contains(20));

        verify(playerDaoMock, times(1)).findById(id);
        verify(playerDaoMock, times(1)).save(player);
    }

    @Test
    void testAddPlayerMonster() {
        when(playerDaoMock.findById(id)).thenReturn(Optional.of(player));

        playerServiceMock.addPlayerMonster(id, 30);

        assertTrue(player.getMonsters().contains(30));

        verify(playerDaoMock, times(1)).findById(id);
        verify(playerDaoMock, times(1)).save(player);
    }
    **/
}
