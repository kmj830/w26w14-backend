-- ============================================================================
-- FC Online 스카우트 노트 - 초기 시드 데이터 (공식 넥슨 CDN 이미지 20명)
-- 주의: 실행 전 아래 이메일('test@fconline.com')을
--       Supabase Authentication에 등록된 본인 테스트 계정 이메일로 바꾸세요.
-- ============================================================================

INSERT INTO public.players (
    user_id, spid, name, season, position, ovr, salary, grade,
    nationality, club, preferred_foot, rating, image_url, season_image_url, review
)
VALUES
-- FW (8명)
(
    (SELECT id FROM auth.users WHERE email = 'test@fconline.com'),
    864200104, '손흥민', 'TK', 'LW', 117, 28, 5,
    '대한민국', '대한민국 국가대표', '양발 (5/5)', 5,
    'https://fco.dn.nexoncdn.co.kr/live/externalAssets/common/playersAction/p864200104.png',
    'https://ssl.nexon.com/s2/game/fc/online/obt/externalAssets/new/season/tk.png',
    '양발 감아차기 궤적이 독보적이며 역습 침투 속도가 매우 빠름. 윙어뿐 아니라 투톱 ST로 기용해도 박스 안팎 결정력이 안정적임.'
),
(
    (SELECT id FROM auth.users WHERE email = 'test@fconline.com'),
    100191208, '차범근', 'ICON TM', 'ST', 120, 30, 3,
    '대한민국', '대한민국 국가대표', '양발 (5/5)', 5,
    'https://fco.dn.nexoncdn.co.kr/live/externalAssets/common/playersAction/p100191208.png',
    'https://ssl.nexon.com/s2/game/fc/online/obt/externalAssets/new/season/icontm.png',
    '폭발적인 직선 주력과 탄탄한 몸싸움으로 수비 라인을 정면 돌파함. 대한민국·분데스리가 팀컬러의 핵심 원톱 자원.'
),
(
    (SELECT id FROM auth.users WHERE email = 'test@fconline.com'),
    100037576, '호나우두', 'ICON TM', 'ST', 122, 31, 3,
    '브라질', '레알 마드리드', '양발 (5/5)', 5,
    'https://fco.dn.nexoncdn.co.kr/live/externalAssets/common/playersAction/p100037576.png',
    'https://ssl.nexon.com/s2/game/fc/online/obt/externalAssets/new/season/icontm.png',
    '침투 타이밍, 방향 전환, 양발 슈팅 파워까지 최상위권 성능을 보여줌. 박스 안 퍼스트 터치 후 ZD·DD 마무리 성공률이 매우 높음.'
),
(
    (SELECT id FROM auth.users WHERE email = 'test@fconline.com'),
    866020801, '크리스티아누 호날두', '26 TOTS', 'ST', 119, 29, 5,
    '포르투갈', '레알 마드리드', '오른발 (4/5)', 5,
    'https://fco.dn.nexoncdn.co.kr/live/externalAssets/common/playersAction/p866020801.png',
    'https://ssl.nexon.com/s2/game/fc/online/obt/externalAssets/new/season/26tots.png',
    '제공권과 위치 선정이 뛰어나 크로스 전술에서 존재감이 큼. 강력한 중거리 슛과 헤더로 밀집 수비를 깨는 데 유리함.'
),
(
    (SELECT id FROM auth.users WHERE email = 'test@fconline.com'),
    866158023, '리오넬 메시', '26 TOTS', 'RW', 119, 28, 5,
    '아르헨티나', 'FC 바르셀로나', '왼발 (5/4)', 5,
    'https://fco.dn.nexoncdn.co.kr/live/externalAssets/common/playersAction/p866158023.png',
    'https://ssl.nexon.com/s2/game/fc/online/obt/externalAssets/new/season/26tots.png',
    '좁은 공간에서 짧은 드리블 체감이 가장 부드러운 선수. 오른쪽에서 중앙으로 접고 들어가는 왼발 감아차기가 치명적임.'
),
(
    (SELECT id FROM auth.users WHERE email = 'test@fconline.com'),
    854231747, '킬리안 음바페', '26 TOTY', 'ST', 119, 29, 5,
    '프랑스', '레알 마드리드', '오른발 (4/5)', 5,
    'https://fco.dn.nexoncdn.co.kr/live/externalAssets/common/playersAction/p854231747.png',
    'https://ssl.nexon.com/s2/game/fc/online/obt/externalAssets/new/season/26toty.png',
    '뒷공간 침투 시 치달 속도가 압도적이며 수비 뒷공간을 여는 움직임이 뛰어남. 약발 4는 박스 안에서 각을 잘 잡으면 무난함.'
),
(
    (SELECT id FROM auth.users WHERE email = 'test@fconline.com'),
    854239085, '엘링 홀란', '26 TOTY', 'ST', 118, 28, 5,
    '노르웨이', '맨체스터 시티', '왼발 (5/4)', 4,
    'https://fco.dn.nexoncdn.co.kr/live/externalAssets/common/playersAction/p854239085.png',
    'https://ssl.nexon.com/s2/game/fc/online/obt/externalAssets/new/season/26toty.png',
    '큰 신장에 빠른 주력을 겸비한 타깃형 스트라이커. 드리블 방향 전환은 다소 묵직하지만 왼발 강슛과 경합 능력이 확실함.'
),
(
    (SELECT id FROM auth.users WHERE email = 'test@fconline.com'),
    866277643, '라민 야말', '26 TOTS', 'RW', 116, 26, 6,
    '스페인', 'FC 바르셀로나', '왼발 (5/4)', 4,
    'https://fco.dn.nexoncdn.co.kr/live/externalAssets/common/playersAction/p866277643.png',
    'https://ssl.nexon.com/s2/game/fc/online/obt/externalAssets/new/season/26tots.png',
    '가벼운 민첩성과 빠른 개인기 연계가 장점. 피지컬 경합에서는 약하므로 측면에서 템포 드리블과 컷백 위주로 활용 추천.'
),

-- MF (6명)
(
    (SELECT id FROM auth.users WHERE email = 'test@fconline.com'),
    100039943, '박지성', 'ICON TM', 'LM', 117, 27, 3,
    '대한민국', '맨체스터 유나이티드', '양발 (5/5)', 5,
    'https://fco.dn.nexoncdn.co.kr/live/externalAssets/common/playersAction/p100039943.png',
    'https://ssl.nexon.com/s2/game/fc/online/obt/externalAssets/new/season/icontm.png',
    '후반 막판까지 떨어지지 않는 스태미나와 왕성한 활동량이 강점. 측면 미드필더·중미·수미까지 멀티 포지션 소화가 가능함.'
),
(
    (SELECT id FROM auth.users WHERE email = 'test@fconline.com'),
    856243780, '이강인', '25 UCL', 'CAM', 114, 25, 6,
    '대한민국', '파리 생제르맹', '왼발 (5/4)', 4,
    'https://fco.dn.nexoncdn.co.kr/live/externalAssets/common/playersAction/p856243780.png',
    'https://ssl.nexon.com/s2/game/fc/online/obt/externalAssets/new/season/25ucl.png',
    '탈압박 드리블과 정교한 왼발 스루패스가 뛰어남. 급여 대비 공격 전개 효율이 좋아 2선 플레이메이커로 쓰기 좋음.'
),
(
    (SELECT id FROM auth.users WHERE email = 'test@fconline.com'),
    100214100, '루드 굴리트', 'ICON TM', 'CM', 121, 31, 3,
    '네덜란드', 'AC 밀란', '양발 (5/5)', 5,
    'https://fco.dn.nexoncdn.co.kr/live/externalAssets/common/playersAction/p100214100.png',
    'https://ssl.nexon.com/s2/game/fc/online/obt/externalAssets/new/season/icontm.png',
    'FC 온라인 중원의 상징적인 육각형 선수. 피지컬, 제공권, 활동량, 양발 중거리 슛 모두 약점이 없어 CAM·CM·CDM 어디든 최상급.'
),
(
    (SELECT id FROM auth.users WHERE email = 'test@fconline.com'),
    100001397, '지네딘 지단', 'ICON TM', 'CAM', 121, 30, 3,
    '프랑스', '레알 마드리드', '양발 (5/5)', 5,
    'https://fco.dn.nexoncdn.co.kr/live/externalAssets/common/playersAction/p100001397.png',
    'https://ssl.nexon.com/s2/game/fc/online/obt/externalAssets/new/season/icontm.png',
    '묵직하면서도 부드러운 볼 키핑과 정확한 양발 전진 패스가 일품. 2선 중앙에서 템포 조절과 중거리 마무리를 동시에 담당.'
),
(
    (SELECT id FROM auth.users WHERE email = 'test@fconline.com'),
    100001419, '파트리크 비에이라', 'ICON TM', 'CDM', 119, 29, 3,
    '프랑스', '아스널', '오른발 (4/5)', 5,
    'https://fco.dn.nexoncdn.co.kr/live/externalAssets/common/playersAction/p100001419.png',
    'https://ssl.nexon.com/s2/game/fc/online/obt/externalAssets/new/season/icontm.png',
    '긴 다리에서 나오는 학다리 태클과 넓은 인터셉트 범위가 압도적. 투볼란치에서 수비적 앵커 역할로 안정감이 매우 높음.'
),
(
    (SELECT id FROM auth.users WHERE email = 'test@fconline.com'),
    886252371, '주드 벨링엄', 'EVO-CU', 'CAM', 117, 27, 5,
    '잉글랜드', '레알 마드리드', '오른발 (4/5)', 4,
    'https://fco.dn.nexoncdn.co.kr/live/externalAssets/common/playersAction/p886252371.png',
    'https://ssl.nexon.com/s2/game/fc/online/obt/externalAssets/new/season/evo_cu.png',
    '박스 투 박스 움직임과 세컨드 볼 가담 능력이 뛰어남. 수비 가담도 성실해 4-2-3-1 중앙 공미 또는 4-3-3 메짤라로 적합.'
),

-- DF (4명)
(
    (SELECT id FROM auth.users WHERE email = 'test@fconline.com'),
    856237086, '김민재', '25 UCL', 'CB', 115, 25, 6,
    '대한민국', '바이에른 뮌헨', '오른발 (4/5)', 5,
    'https://fco.dn.nexoncdn.co.kr/live/externalAssets/common/playersAction/p856237086.png',
    'https://ssl.nexon.com/s2/game/fc/online/obt/externalAssets/new/season/25ucl.png',
    '빠른 리커버리 스피드와 강한 대인 몸싸움으로 뒷공간 침투 수비에 강함. 뮌헨·대한민국 스쿼드 필수 센터백.'
),
(
    (SELECT id FROM auth.users WHERE email = 'test@fconline.com'),
    100001109, '파올로 말디니', 'ICON TM', 'CB', 120, 29, 3,
    '이탈리아', 'AC 밀란', '오른발 (4/5)', 5,
    'https://fco.dn.nexoncdn.co.kr/live/externalAssets/common/playersAction/p100001109.png',
    'https://ssl.nexon.com/s2/game/fc/online/obt/externalAssets/new/season/icontm.png',
    '역동작이 적고 AI 위치 선정이 매우 깔끔해 파울 없이 공만 빼내는 태클이 인상적. LB로 내려 써도 안정적임.'
),
(
    (SELECT id FROM auth.users WHERE email = 'test@fconline.com'),
    854203376, '버질 반다이크', '26 TOTY', 'CB', 118, 28, 5,
    '네덜란드', '리버풀', '오른발 (4/5)', 5,
    'https://fco.dn.nexoncdn.co.kr/live/externalAssets/common/playersAction/p854203376.png',
    'https://ssl.nexon.com/s2/game/fc/online/obt/externalAssets/new/season/26toty.png',
    '공중볼 경합과 코너킥 수비·공격 모두에서 절대적인 피지컬 우위를 점함. 발 빠른 파트너 CB와 조합하면 최고 효율.'
),
(
    (SELECT id FROM auth.users WHERE email = 'test@fconline.com'),
    100001040, '호베르투 카를루스', 'ICON TM', 'LB', 117, 26, 3,
    '브라질', '레알 마드리드', '왼발 (5/3)', 4,
    'https://fco.dn.nexoncdn.co.kr/live/externalAssets/common/playersAction/p100001040.png',
    'https://ssl.nexon.com/s2/game/fc/online/obt/externalAssets/new/season/icontm.png',
    '매우 빠른 오버래핑 속도와 강력한 왼발 프리킥·중거리 슛이 매력적. 신장이 작아 파포스트 크로스 수비 시 주의 필요.'
),

-- GK (2명)
(
    (SELECT id FROM auth.users WHERE email = 'test@fconline.com'),
    866192119, '티보 쿠르투아', '26 TOTS', 'GK', 115, 22, 5,
    '벨기에', '레알 마드리드', '왼발 (5/3)', 5,
    'https://fco.dn.nexoncdn.co.kr/live/externalAssets/common/playersAction/p866192119.png',
    'https://ssl.nexon.com/s2/game/fc/online/obt/externalAssets/new/season/26tots.png',
    '199cm 장신에서 나오는 ZD 감아차기 선방 범위가 압도적. 급여 대비 체감 안정성이 높아 가장 선호되는 주전 골키퍼.'
),
(
    (SELECT id FROM auth.users WHERE email = 'test@fconline.com'),
    100001179, '잔루이지 부폰', 'ICON TM', 'GK', 117, 24, 3,
    '이탈리아', '유벤투스', '오른발 (3/5)', 4,
    'https://fco.dn.nexoncdn.co.kr/live/externalAssets/common/playersAction/p100001179.png',
    'https://ssl.nexon.com/s2/game/fc/online/obt/externalAssets/new/season/icontm.png',
    '근거리 1대1 반응 속도와 반사 신경이 뛰어나 박스 안 슈팅을 자주 막아냄. 이탈리아·유벤투스 팀컬러에 최적.'
);
