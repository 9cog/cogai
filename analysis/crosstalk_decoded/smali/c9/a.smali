.class public Lc9/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;
.implements Ljava/lang/Cloneable;


# static fields
.field protected static final t:Ljava/lang/Integer;

.field protected static final u:Ljava/lang/Integer;

.field protected static final v:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field protected static final w:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final x:I


# instance fields
.field private final e:Ljava/lang/String;

.field private f:Ljava/util/TimeZone;

.field protected transient g:Ljava/util/TreeSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/TreeSet<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field protected transient h:Ljava/util/TreeSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/TreeSet<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field protected transient i:Ljava/util/TreeSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/TreeSet<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field protected transient j:Ljava/util/TreeSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/TreeSet<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field protected transient k:Ljava/util/TreeSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/TreeSet<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field protected transient l:Ljava/util/TreeSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/TreeSet<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field protected transient m:Ljava/util/TreeSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/TreeSet<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field protected transient n:Z

.field protected transient o:I

.field protected transient p:Z

.field protected transient q:Z

.field protected transient r:I

.field protected transient s:Z


# direct methods
.method static constructor <clinit>()V
    .locals 12

    const/16 v0, 0x63

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    sput-object v0, Lc9/a;->t:Ljava/lang/Integer;

    const/16 v0, 0x62

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    sput-object v0, Lc9/a;->u:Ljava/lang/Integer;

    new-instance v0, Ljava/util/HashMap;

    const/16 v1, 0x14

    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    sput-object v0, Lc9/a;->v:Ljava/util/Map;

    new-instance v1, Ljava/util/HashMap;

    const/16 v2, 0x3c

    invoke-direct {v1, v2}, Ljava/util/HashMap;-><init>(I)V

    sput-object v1, Lc9/a;->w:Ljava/util/Map;

    const/4 v2, 0x0

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const-string v3, "JAN"

    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v2, 0x1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    const-string v4, "FEB"

    invoke-interface {v0, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v4, 0x2

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const-string v5, "MAR"

    invoke-interface {v0, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v5, 0x3

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const-string v6, "APR"

    invoke-interface {v0, v6, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v6, 0x4

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    const-string v7, "MAY"

    invoke-interface {v0, v7, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v7, 0x5

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    const-string v8, "JUN"

    invoke-interface {v0, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v8, 0x6

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    const-string v9, "JUL"

    invoke-interface {v0, v9, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v9, 0x7

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const-string v10, "AUG"

    invoke-interface {v0, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v10, 0x8

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    const-string v11, "SEP"

    invoke-interface {v0, v11, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v10, 0x9

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    const-string v11, "OCT"

    invoke-interface {v0, v11, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v10, 0xa

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    const-string v11, "NOV"

    invoke-interface {v0, v11, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v10, 0xb

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    const-string v11, "DEC"

    invoke-interface {v0, v11, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "SUN"

    invoke-interface {v1, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "MON"

    invoke-interface {v1, v0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "TUE"

    invoke-interface {v1, v0, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "WED"

    invoke-interface {v1, v0, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "THU"

    invoke-interface {v1, v0, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "FRI"

    invoke-interface {v1, v0, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "SAT"

    invoke-interface {v1, v0, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/util/Calendar;->get(I)I

    move-result v0

    add-int/lit8 v0, v0, 0x64

    sput v0, Lc9/a;->x:I

    return-void
.end method

.method public constructor <init>(Lc9/a;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lc9/a;->f:Ljava/util/TimeZone;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc9/a;->n:Z

    iput v0, p0, Lc9/a;->o:I

    iput-boolean v0, p0, Lc9/a;->p:Z

    iput-boolean v0, p0, Lc9/a;->q:Z

    iput v0, p0, Lc9/a;->r:I

    iput-boolean v0, p0, Lc9/a;->s:Z

    invoke-virtual {p1}, Lc9/a;->i()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lc9/a;->e:Ljava/lang/String;

    :try_start_0
    invoke-virtual {p0, v0}, Lc9/a;->d(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/text/ParseException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-virtual {p1}, Lc9/a;->t()Ljava/util/TimeZone;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lc9/a;->t()Ljava/util/TimeZone;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/TimeZone;->clone()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/TimeZone;

    invoke-virtual {p0, p1}, Lc9/a;->y(Ljava/util/TimeZone;)V

    :cond_0
    return-void

    :catch_0
    new-instance p1, Ljava/lang/AssertionError;

    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    throw p1
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lc9/a;->f:Ljava/util/TimeZone;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc9/a;->n:Z

    iput v0, p0, Lc9/a;->o:I

    iput-boolean v0, p0, Lc9/a;->p:Z

    iput-boolean v0, p0, Lc9/a;->q:Z

    iput v0, p0, Lc9/a;->r:I

    iput-boolean v0, p0, Lc9/a;->s:Z

    if-eqz p1, :cond_0

    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {p1, v0}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lc9/a;->e:Ljava/lang/String;

    invoke-virtual {p0, p1}, Lc9/a;->d(Ljava/lang/String;)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "cronExpression cannot be null"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private e(III)V
    .locals 2

    const/16 v0, 0x3b

    if-le p1, v0, :cond_1

    if-eqz p2, :cond_0

    const/4 v0, 0x1

    if-eq p2, v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance p2, Ljava/text/ParseException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Increment > 60 : "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1, p3}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p2

    :cond_1
    :goto_0
    const/16 v0, 0x17

    if-le p1, v0, :cond_3

    const/4 v0, 0x2

    if-eq p2, v0, :cond_2

    goto :goto_1

    :cond_2
    new-instance p2, Ljava/text/ParseException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Increment > 24 : "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1, p3}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p2

    :cond_3
    :goto_1
    const/16 v0, 0x1f

    if-le p1, v0, :cond_5

    const/4 v0, 0x3

    if-eq p2, v0, :cond_4

    goto :goto_2

    :cond_4
    new-instance p2, Ljava/text/ParseException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Increment > 31 : "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1, p3}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p2

    :cond_5
    :goto_2
    const/4 v0, 0x7

    if-le p1, v0, :cond_7

    const/4 v0, 0x5

    if-eq p2, v0, :cond_6

    goto :goto_3

    :cond_6
    new-instance p2, Ljava/text/ParseException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Increment > 7 : "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1, p3}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p2

    :cond_7
    :goto_3
    const/16 v0, 0xc

    if-le p1, v0, :cond_9

    const/4 v0, 0x4

    if-eq p2, v0, :cond_8

    goto :goto_4

    :cond_8
    new-instance p2, Ljava/text/ParseException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Increment > 12 : "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1, p3}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p2

    :cond_9
    :goto_4
    return-void
.end method

.method public static w(Ljava/lang/String;)Z
    .locals 1

    :try_start_0
    new-instance v0, Lc9/a;

    invoke-direct {v0, p0}, Lc9/a;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/text/ParseException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 p0, 0x1

    return p0

    :catch_0
    const/4 p0, 0x0

    return p0
.end method


# virtual methods
.method protected A(ILjava/lang/String;I)I
    .locals 12

    invoke-virtual {p0, p1, p2}, Lc9/a;->z(ILjava/lang/String;)I

    move-result p1

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v0

    if-lt p1, v0, :cond_0

    return p1

    :cond_0
    invoke-virtual {p2, p1}, Ljava/lang/String;->charAt(I)C

    move-result v0

    const/16 v1, 0x41

    const/16 v2, 0x4c

    const/16 v3, 0x2d

    const/4 v4, 0x0

    const/4 v5, 0x5

    const/4 v6, -0x1

    const/4 v7, 0x3

    const/4 v8, 0x1

    if-lt v0, v1, :cond_d

    const/16 v1, 0x5a

    if-gt v0, v1, :cond_d

    const-string v1, "L"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    const-string v1, "LW"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    const-string v1, "^L-[0-9]*[W]?"

    invoke-virtual {p2, v1}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_d

    add-int/lit8 v0, p1, 0x3

    invoke-virtual {p2, p1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v1

    const/4 v9, 0x4

    const-string v10, "\'"

    if-ne p3, v9, :cond_4

    invoke-virtual {p0, v1}, Lc9/a;->l(Ljava/lang/String;)I

    move-result v2

    add-int/2addr v2, v8

    const-string v5, "Invalid Month value: \'"

    if-lez v2, :cond_3

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v1

    if-le v1, v0, :cond_2

    invoke-virtual {p2, v0}, Ljava/lang/String;->charAt(I)C

    move-result v0

    if-ne v0, v3, :cond_2

    add-int/lit8 p1, p1, 0x4

    add-int/lit8 v0, p1, 0x3

    invoke-virtual {p2, p1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p2}, Lc9/a;->l(Ljava/lang/String;)I

    move-result v0

    add-int/2addr v0, v8

    if-lez v0, :cond_1

    goto/16 :goto_2

    :cond_1
    new-instance p3, Ljava/text/ParseException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p3, p2, p1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p3

    :cond_2
    :goto_0
    const/4 v0, -0x1

    goto/16 :goto_2

    :cond_3
    new-instance p2, Ljava/text/ParseException;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-direct {p2, p3, p1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p2

    :cond_4
    if-ne p3, v5, :cond_c

    invoke-virtual {p0, v1}, Lc9/a;->j(Ljava/lang/String;)I

    move-result v9

    const-string v11, "Invalid Day-of-Week value: \'"

    if-ltz v9, :cond_b

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v1

    if-le v1, v0, :cond_9

    invoke-virtual {p2, v0}, Ljava/lang/String;->charAt(I)C

    move-result v0

    if-ne v0, v3, :cond_6

    add-int/lit8 p1, p1, 0x4

    add-int/lit8 v0, p1, 0x3

    invoke-virtual {p2, p1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p2}, Lc9/a;->j(Ljava/lang/String;)I

    move-result v0

    if-ltz v0, :cond_5

    move v2, v9

    goto :goto_2

    :cond_5
    new-instance p3, Ljava/text/ParseException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p3, p2, p1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p3

    :cond_6
    const/16 v1, 0x23

    if-ne v0, v1, :cond_8

    add-int/lit8 p1, p1, 0x4

    :try_start_0
    invoke-virtual {p2, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p2

    iput p2, p0, Lc9/a;->o:I

    if-lt p2, v8, :cond_7

    if-gt p2, v5, :cond_7

    goto :goto_1

    :cond_7
    new-instance p2, Ljava/lang/Exception;

    invoke-direct {p2}, Ljava/lang/Exception;-><init>()V

    throw p2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    new-instance p2, Ljava/text/ParseException;

    const-string p3, "A numeric value between 1 and 5 must follow the \'#\' option"

    invoke-direct {p2, p3, p1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p2

    :cond_8
    if-ne v0, v2, :cond_9

    iput-boolean v8, p0, Lc9/a;->n:Z

    add-int/lit8 p1, p1, 0x1

    :cond_9
    :goto_1
    move v2, v9

    goto/16 :goto_0

    :goto_2
    if-eq v0, v6, :cond_a

    const/4 v4, 0x1

    :cond_a
    invoke-virtual {p0, v2, v0, v4, p3}, Lc9/a;->c(IIII)V

    add-int/2addr p1, v7

    return p1

    :cond_b
    new-instance p2, Ljava/text/ParseException;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p3, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-direct {p2, p3, p1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p2

    :cond_c
    new-instance p2, Ljava/text/ParseException;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Illegal characters for this position: \'"

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-direct {p2, p3, p1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p2

    :cond_d
    const/16 v1, 0x3f

    const/16 v9, 0x9

    const/16 v10, 0x20

    if-ne v0, v1, :cond_14

    add-int/2addr p1, v8

    add-int/lit8 v0, p1, 0x1

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v1

    if-ge v0, v1, :cond_f

    invoke-virtual {p2, p1}, Ljava/lang/String;->charAt(I)C

    move-result v1

    if-eq v1, v10, :cond_f

    invoke-virtual {p2, v0}, Ljava/lang/String;->charAt(I)C

    move-result v0

    if-ne v0, v9, :cond_e

    goto :goto_3

    :cond_e
    new-instance p3, Ljava/text/ParseException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Illegal character after \'?\': "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/String;->charAt(I)C

    move-result p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p3, p2, p1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p3

    :cond_f
    :goto_3
    if-eq p3, v5, :cond_11

    if-ne p3, v7, :cond_10

    goto :goto_4

    :cond_10
    new-instance p2, Ljava/text/ParseException;

    const-string p3, "\'?\' can only be specified for Day-of-Month or Day-of-Week."

    invoke-direct {p2, p3, p1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p2

    :cond_11
    :goto_4
    const/16 p2, 0x62

    if-ne p3, v5, :cond_13

    iget-boolean v0, p0, Lc9/a;->p:Z

    if-nez v0, :cond_13

    iget-object v0, p0, Lc9/a;->j:Ljava/util/TreeSet;

    invoke-virtual {v0}, Ljava/util/TreeSet;->last()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-eq v0, p2, :cond_12

    goto :goto_5

    :cond_12
    new-instance p2, Ljava/text/ParseException;

    const-string p3, "\'?\' can only be specified for Day-of-Month -OR- Day-of-Week."

    invoke-direct {p2, p3, p1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p2

    :cond_13
    :goto_5
    invoke-virtual {p0, p2, v6, v4, p3}, Lc9/a;->c(IIII)V

    return p1

    :cond_14
    const/16 v1, 0x2f

    const/16 v11, 0x2a

    if-eq v0, v11, :cond_1f

    if-ne v0, v1, :cond_15

    goto/16 :goto_7

    :cond_15
    if-ne v0, v2, :cond_1b

    add-int/2addr p1, v8

    if-ne p3, v7, :cond_16

    iput-boolean v8, p0, Lc9/a;->p:Z

    :cond_16
    if-ne p3, v5, :cond_17

    const/4 v0, 0x7

    invoke-virtual {p0, v0, v0, v4, p3}, Lc9/a;->c(IIII)V

    :cond_17
    if-ne p3, v7, :cond_1a

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result p3

    if-le p3, p1, :cond_1a

    invoke-virtual {p2, p1}, Ljava/lang/String;->charAt(I)C

    move-result p3

    if-ne p3, v3, :cond_19

    add-int/lit8 p1, p1, 0x1

    invoke-virtual {p0, v4, p2, p1}, Lc9/a;->u(ILjava/lang/String;I)Lc9/b;

    move-result-object p3

    iget v0, p3, Lc9/b;->a:I

    iput v0, p0, Lc9/a;->r:I

    const/16 v1, 0x1e

    if-gt v0, v1, :cond_18

    iget p1, p3, Lc9/b;->b:I

    goto :goto_6

    :cond_18
    new-instance p2, Ljava/text/ParseException;

    const-string p3, "Offset from last day must be <= 30"

    invoke-direct {p2, p3, p1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p2

    :cond_19
    :goto_6
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result p3

    if-le p3, p1, :cond_1a

    invoke-virtual {p2, p1}, Ljava/lang/String;->charAt(I)C

    move-result p2

    const/16 p3, 0x57

    if-ne p2, p3, :cond_1a

    iput-boolean v8, p0, Lc9/a;->q:Z

    add-int/lit8 p1, p1, 0x1

    :cond_1a
    return p1

    :cond_1b
    const/16 v1, 0x30

    if-lt v0, v1, :cond_1e

    const/16 v2, 0x39

    if-gt v0, v2, :cond_1e

    invoke-static {v0}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    add-int/2addr p1, v8

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v3

    if-lt p1, v3, :cond_1c

    invoke-virtual {p0, v0, v6, v6, p3}, Lc9/a;->c(IIII)V

    return p1

    :cond_1c
    invoke-virtual {p2, p1}, Ljava/lang/String;->charAt(I)C

    move-result v3

    if-lt v3, v1, :cond_1d

    if-gt v3, v2, :cond_1d

    invoke-virtual {p0, v0, p2, p1}, Lc9/a;->u(ILjava/lang/String;I)Lc9/b;

    move-result-object p1

    iget v0, p1, Lc9/b;->a:I

    iget p1, p1, Lc9/b;->b:I

    :cond_1d
    invoke-virtual {p0, p1, p2, v0, p3}, Lc9/a;->f(ILjava/lang/String;II)I

    move-result p1

    return p1

    :cond_1e
    new-instance p2, Ljava/text/ParseException;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Unexpected character: "

    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-direct {p2, p3, p1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p2

    :cond_1f
    :goto_7
    const/16 v2, 0x63

    if-ne v0, v11, :cond_20

    add-int/lit8 v3, p1, 0x1

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v5

    if-lt v3, v5, :cond_20

    invoke-virtual {p0, v2, v6, v4, p3}, Lc9/a;->c(IIII)V

    return v3

    :cond_20
    if-ne v0, v1, :cond_22

    add-int/lit8 v3, p1, 0x1

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v4

    if-ge v3, v4, :cond_21

    invoke-virtual {p2, v3}, Ljava/lang/String;->charAt(I)C

    move-result v4

    if-eq v4, v10, :cond_21

    invoke-virtual {p2, v3}, Ljava/lang/String;->charAt(I)C

    move-result v3

    if-eq v3, v9, :cond_21

    goto :goto_8

    :cond_21
    new-instance p2, Ljava/text/ParseException;

    const-string p3, "\'/\' must be followed by an integer."

    invoke-direct {p2, p3, p1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p2

    :cond_22
    :goto_8
    if-ne v0, v11, :cond_23

    add-int/lit8 p1, p1, 0x1

    :cond_23
    invoke-virtual {p2, p1}, Ljava/lang/String;->charAt(I)C

    move-result v0

    if-ne v0, v1, :cond_26

    add-int/lit8 p1, p1, 0x1

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v0

    if-ge p1, v0, :cond_25

    invoke-virtual {p0, p2, p1}, Lc9/a;->p(Ljava/lang/String;I)I

    move-result p2

    add-int/2addr p1, v8

    const/16 v0, 0xa

    if-le p2, v0, :cond_24

    add-int/lit8 p1, p1, 0x1

    :cond_24
    invoke-direct {p0, p2, p3, p1}, Lc9/a;->e(III)V

    move v8, p2

    goto :goto_9

    :cond_25
    new-instance p2, Ljava/text/ParseException;

    const-string p3, "Unexpected end of string."

    invoke-direct {p2, p3, p1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p2

    :cond_26
    :goto_9
    invoke-virtual {p0, v2, v6, v8, p3}, Lc9/a;->c(IIII)V

    return p1
.end method

.method protected c(IIII)V
    .locals 17

    move/from16 v0, p1

    move/from16 v1, p2

    move/from16 v2, p3

    move-object/from16 v3, p0

    move/from16 v4, p4

    invoke-virtual {v3, v4}, Lc9/a;->q(I)Ljava/util/TreeSet;

    move-result-object v5

    const/4 v6, 0x2

    const/4 v7, 0x5

    const/16 v8, 0x17

    const/4 v9, 0x4

    const/4 v10, 0x3

    const/16 v13, 0xc

    const/16 v14, 0x1f

    const/4 v15, 0x1

    const/16 v11, 0x63

    const/4 v12, -0x1

    if-eqz v4, :cond_e

    if-ne v4, v15, :cond_0

    goto :goto_2

    :cond_0
    if-ne v4, v6, :cond_4

    if-ltz v0, :cond_1

    if-gt v0, v8, :cond_1

    if-le v1, v8, :cond_2

    :cond_1
    if-ne v0, v11, :cond_3

    :cond_2
    :goto_0
    const/16 v8, 0x3b

    const/4 v13, 0x7

    goto :goto_3

    :cond_3
    new-instance v0, Ljava/text/ParseException;

    const-string v1, "Hour values must be between 0 and 23"

    invoke-direct {v0, v1, v12}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw v0

    :cond_4
    const/16 v8, 0x62

    if-ne v4, v10, :cond_7

    if-lt v0, v15, :cond_5

    if-gt v0, v14, :cond_5

    if-le v1, v14, :cond_2

    :cond_5
    if-eq v0, v11, :cond_2

    if-ne v0, v8, :cond_6

    goto :goto_0

    :cond_6
    new-instance v0, Ljava/text/ParseException;

    const-string v1, "Day of month values must be between 1 and 31"

    invoke-direct {v0, v1, v12}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw v0

    :cond_7
    if-ne v4, v9, :cond_a

    if-lt v0, v15, :cond_8

    if-gt v0, v13, :cond_8

    if-le v1, v13, :cond_2

    :cond_8
    if-ne v0, v11, :cond_9

    goto :goto_0

    :cond_9
    new-instance v0, Ljava/text/ParseException;

    const-string v1, "Month values must be between 1 and 12"

    invoke-direct {v0, v1, v12}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw v0

    :cond_a
    const/4 v13, 0x7

    if-ne v4, v7, :cond_d

    if-eqz v0, :cond_b

    if-gt v0, v13, :cond_b

    if-le v1, v13, :cond_d

    :cond_b
    if-eq v0, v11, :cond_d

    if-ne v0, v8, :cond_c

    goto :goto_1

    :cond_c
    new-instance v0, Ljava/text/ParseException;

    const-string v1, "Day-of-Week values must be between 1 and 7"

    invoke-direct {v0, v1, v12}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw v0

    :cond_d
    :goto_1
    const/16 v8, 0x3b

    goto :goto_3

    :cond_e
    :goto_2
    const/4 v13, 0x7

    const/16 v8, 0x3b

    if-ltz v0, :cond_f

    if-gt v0, v8, :cond_f

    if-le v1, v8, :cond_10

    :cond_f
    if-ne v0, v11, :cond_2a

    :cond_10
    :goto_3
    if-eqz v2, :cond_11

    if-ne v2, v12, :cond_13

    :cond_11
    if-eq v0, v11, :cond_13

    if-eq v0, v12, :cond_12

    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    goto :goto_4

    :cond_12
    sget-object v0, Lc9/a;->u:Ljava/lang/Integer;

    :goto_4
    invoke-virtual {v5, v0}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    return-void

    :cond_13
    if-ne v0, v11, :cond_14

    if-gtz v2, :cond_14

    sget-object v2, Lc9/a;->t:Ljava/lang/Integer;

    invoke-virtual {v5, v2}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    const/4 v2, 0x1

    :cond_14
    const/16 v16, 0x0

    if-eqz v4, :cond_21

    if-ne v4, v15, :cond_15

    goto :goto_7

    :cond_15
    if-ne v4, v6, :cond_17

    if-ne v1, v12, :cond_16

    const/16 v1, 0x17

    :cond_16
    if-eq v0, v12, :cond_23

    if-ne v0, v11, :cond_24

    goto :goto_8

    :cond_17
    if-ne v4, v10, :cond_1a

    if-ne v1, v12, :cond_18

    const/16 v1, 0x1f

    :cond_18
    if-eq v0, v12, :cond_19

    if-ne v0, v11, :cond_24

    :cond_19
    :goto_5
    const/4 v0, 0x1

    goto :goto_9

    :cond_1a
    if-ne v4, v9, :cond_1c

    if-ne v1, v12, :cond_1b

    const/16 v1, 0xc

    :cond_1b
    if-eq v0, v12, :cond_19

    if-ne v0, v11, :cond_24

    :goto_6
    goto :goto_5

    :cond_1c
    if-ne v4, v7, :cond_1e

    if-ne v1, v12, :cond_1d

    const/4 v1, 0x7

    :cond_1d
    if-eq v0, v12, :cond_19

    if-ne v0, v11, :cond_24

    goto :goto_6

    :cond_1e
    const/4 v6, 0x6

    if-ne v4, v6, :cond_24

    if-ne v1, v12, :cond_1f

    sget v1, Lc9/a;->x:I

    :cond_1f
    if-eq v0, v12, :cond_20

    if-ne v0, v11, :cond_24

    :cond_20
    const/16 v0, 0x7b2

    goto :goto_9

    :cond_21
    :goto_7
    if-ne v1, v12, :cond_22

    const/16 v1, 0x3b

    :cond_22
    if-eq v0, v12, :cond_23

    if-ne v0, v11, :cond_24

    :cond_23
    :goto_8
    const/4 v0, 0x0

    :cond_24
    :goto_9
    if-ge v1, v0, :cond_25

    const/16 v6, 0x3c

    packed-switch v4, :pswitch_data_0

    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Unexpected type encountered"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Start year must be less than stop year"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_1
    const/4 v6, 0x7

    goto :goto_a

    :pswitch_2
    const/16 v6, 0xc

    goto :goto_a

    :pswitch_3
    const/16 v6, 0x1f

    goto :goto_a

    :pswitch_4
    const/16 v6, 0x18

    :goto_a
    :pswitch_5
    add-int/2addr v1, v6

    goto :goto_b

    :cond_25
    const/4 v6, -0x1

    :goto_b
    if-gt v0, v1, :cond_29

    if-ne v6, v12, :cond_26

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    :goto_c
    invoke-virtual {v5, v8}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    goto :goto_d

    :cond_26
    rem-int v8, v0, v6

    if-nez v8, :cond_28

    if-eq v4, v9, :cond_27

    if-eq v4, v7, :cond_27

    if-ne v4, v10, :cond_28

    :cond_27
    move v8, v6

    :cond_28
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    goto :goto_c

    :goto_d
    add-int/2addr v0, v2

    goto :goto_b

    :cond_29
    return-void

    :cond_2a
    new-instance v0, Ljava/text/ParseException;

    const-string v1, "Minute and Second values must be between 0 and 59"

    invoke-direct {v0, v1, v12}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public clone()Ljava/lang/Object;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    new-instance v0, Lc9/a;

    invoke-direct {v0, p0}, Lc9/a;-><init>(Lc9/a;)V

    return-object v0
.end method

.method protected d(Ljava/lang/String;)V
    .locals 10

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc9/a;->s:Z

    const/4 v1, 0x0

    :try_start_0
    iget-object v2, p0, Lc9/a;->g:Ljava/util/TreeSet;

    if-nez v2, :cond_0

    new-instance v2, Ljava/util/TreeSet;

    invoke-direct {v2}, Ljava/util/TreeSet;-><init>()V

    iput-object v2, p0, Lc9/a;->g:Ljava/util/TreeSet;

    :cond_0
    iget-object v2, p0, Lc9/a;->h:Ljava/util/TreeSet;

    if-nez v2, :cond_1

    new-instance v2, Ljava/util/TreeSet;

    invoke-direct {v2}, Ljava/util/TreeSet;-><init>()V

    iput-object v2, p0, Lc9/a;->h:Ljava/util/TreeSet;

    :cond_1
    iget-object v2, p0, Lc9/a;->i:Ljava/util/TreeSet;

    if-nez v2, :cond_2

    new-instance v2, Ljava/util/TreeSet;

    invoke-direct {v2}, Ljava/util/TreeSet;-><init>()V

    iput-object v2, p0, Lc9/a;->i:Ljava/util/TreeSet;

    :cond_2
    iget-object v2, p0, Lc9/a;->j:Ljava/util/TreeSet;

    if-nez v2, :cond_3

    new-instance v2, Ljava/util/TreeSet;

    invoke-direct {v2}, Ljava/util/TreeSet;-><init>()V

    iput-object v2, p0, Lc9/a;->j:Ljava/util/TreeSet;

    :cond_3
    iget-object v2, p0, Lc9/a;->k:Ljava/util/TreeSet;

    if-nez v2, :cond_4

    new-instance v2, Ljava/util/TreeSet;

    invoke-direct {v2}, Ljava/util/TreeSet;-><init>()V

    iput-object v2, p0, Lc9/a;->k:Ljava/util/TreeSet;

    :cond_4
    iget-object v2, p0, Lc9/a;->l:Ljava/util/TreeSet;

    if-nez v2, :cond_5

    new-instance v2, Ljava/util/TreeSet;

    invoke-direct {v2}, Ljava/util/TreeSet;-><init>()V

    iput-object v2, p0, Lc9/a;->l:Ljava/util/TreeSet;

    :cond_5
    iget-object v2, p0, Lc9/a;->m:Ljava/util/TreeSet;

    if-nez v2, :cond_6

    new-instance v2, Ljava/util/TreeSet;

    invoke-direct {v2}, Ljava/util/TreeSet;-><init>()V

    iput-object v2, p0, Lc9/a;->m:Ljava/util/TreeSet;

    :cond_6
    new-instance v2, Ljava/util/StringTokenizer;

    const-string v3, " \t"

    invoke-direct {v2, p1, v3, v1}, Ljava/util/StringTokenizer;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    const/4 v3, 0x0

    :goto_0
    invoke-virtual {v2}, Ljava/util/StringTokenizer;->hasMoreTokens()Z

    move-result v4

    const/4 v5, 0x3

    const/4 v6, 0x6

    const/4 v7, 0x5

    if-eqz v4, :cond_e

    if-gt v3, v6, :cond_e

    invoke-virtual {v2}, Ljava/util/StringTokenizer;->nextToken()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v4
    :try_end_0
    .catch Ljava/text/ParseException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const/16 v6, 0x4c

    const-string v8, ","

    const/4 v9, -0x1

    if-ne v3, v5, :cond_8

    :try_start_1
    invoke-virtual {v4, v6}, Ljava/lang/String;->indexOf(I)I

    move-result v5

    if-eq v5, v9, :cond_8

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v5

    if-le v5, v0, :cond_8

    invoke-virtual {v4, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v5

    if-nez v5, :cond_7

    goto :goto_1

    :cond_7
    new-instance p1, Ljava/text/ParseException;

    const-string v0, "Support for specifying \'L\' and \'LW\' with other days of the month is not implemented"

    invoke-direct {p1, v0, v9}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p1

    :cond_8
    :goto_1
    if-ne v3, v7, :cond_a

    invoke-virtual {v4, v6}, Ljava/lang/String;->indexOf(I)I

    move-result v5

    if-eq v5, v9, :cond_a

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v5

    if-le v5, v0, :cond_a

    invoke-virtual {v4, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v5

    if-nez v5, :cond_9

    goto :goto_2

    :cond_9
    new-instance p1, Ljava/text/ParseException;

    const-string v0, "Support for specifying \'L\' with other days of the week is not implemented"

    invoke-direct {p1, v0, v9}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p1

    :cond_a
    :goto_2
    if-ne v3, v7, :cond_c

    const/16 v5, 0x23

    invoke-virtual {v4, v5}, Ljava/lang/String;->indexOf(I)I

    move-result v6

    if-eq v6, v9, :cond_c

    invoke-virtual {v4, v5}, Ljava/lang/String;->indexOf(I)I

    move-result v6

    add-int/2addr v6, v0

    invoke-virtual {v4, v5, v6}, Ljava/lang/String;->indexOf(II)I

    move-result v5

    if-ne v5, v9, :cond_b

    goto :goto_3

    :cond_b
    new-instance p1, Ljava/text/ParseException;

    const-string v0, "Support for specifying multiple \"nth\" days is not implemented."

    invoke-direct {p1, v0, v9}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p1

    :cond_c
    :goto_3
    new-instance v5, Ljava/util/StringTokenizer;

    invoke-direct {v5, v4, v8}, Ljava/util/StringTokenizer;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    :goto_4
    invoke-virtual {v5}, Ljava/util/StringTokenizer;->hasMoreTokens()Z

    move-result v4

    if-eqz v4, :cond_d

    invoke-virtual {v5}, Ljava/util/StringTokenizer;->nextToken()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0, v1, v4, v3}, Lc9/a;->A(ILjava/lang/String;I)I

    goto :goto_4

    :cond_d
    add-int/lit8 v3, v3, 0x1

    goto/16 :goto_0

    :cond_e
    if-le v3, v7, :cond_14

    if-gt v3, v6, :cond_f

    const-string p1, "*"

    invoke-virtual {p0, v1, p1, v6}, Lc9/a;->A(ILjava/lang/String;I)I

    :cond_f
    invoke-virtual {p0, v7}, Lc9/a;->q(I)Ljava/util/TreeSet;

    move-result-object p1

    invoke-virtual {p0, v5}, Lc9/a;->q(I)Ljava/util/TreeSet;

    move-result-object v2

    sget-object v3, Lc9/a;->u:Ljava/lang/Integer;

    invoke-virtual {v2, v3}, Ljava/util/TreeSet;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_10

    const/4 v2, 0x1

    goto :goto_5

    :cond_10
    const/4 v2, 0x0

    :goto_5
    invoke-virtual {p1, v3}, Ljava/util/TreeSet;->contains(Ljava/lang/Object;)Z

    move-result p1

    xor-int/2addr p1, v0

    if-eqz v2, :cond_11

    if-eqz p1, :cond_12

    :cond_11
    if-eqz p1, :cond_13

    if-nez v2, :cond_13

    :cond_12
    return-void

    :cond_13
    new-instance p1, Ljava/text/ParseException;

    const-string v0, "Support for specifying both a day-of-week AND a day-of-month parameter is not implemented."

    invoke-direct {p1, v0, v1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p1

    :cond_14
    new-instance v0, Ljava/text/ParseException;

    const-string v2, "Unexpected end of expression."

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    invoke-direct {v0, v2, p1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw v0
    :try_end_1
    .catch Ljava/text/ParseException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    :catch_0
    move-exception p1

    new-instance v0, Ljava/text/ParseException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Illegal cron expression format ("

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ")"

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1, v1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw v0

    :catch_1
    move-exception p1

    throw p1
.end method

.method protected f(ILjava/lang/String;II)I
    .locals 7

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, -0x1

    if-lt p1, v0, :cond_0

    invoke-virtual {p0, p3, v1, v1, p4}, Lc9/a;->c(IIII)V

    return p1

    :cond_0
    invoke-virtual {p2, p1}, Ljava/lang/String;->charAt(I)C

    move-result v0

    const/16 v2, 0x4c

    const-string v3, ")"

    const/4 v4, 0x5

    const/4 v5, 0x1

    if-ne v0, v2, :cond_3

    if-ne p4, v4, :cond_2

    if-lt p3, v5, :cond_1

    const/4 p2, 0x7

    if-gt p3, p2, :cond_1

    iput-boolean v5, p0, Lc9/a;->n:Z

    invoke-virtual {p0, p4}, Lc9/a;->q(I)Ljava/util/TreeSet;

    move-result-object p2

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    invoke-virtual {p2, p3}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    add-int/2addr p1, v5

    return p1

    :cond_1
    new-instance p1, Ljava/text/ParseException;

    const-string p2, "Day-of-Week values must be between 1 and 7"

    invoke-direct {p1, p2, v1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p1

    :cond_2
    new-instance p2, Ljava/text/ParseException;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    const-string p4, "\'L\' option is not valid here. (pos="

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-direct {p2, p3, p1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p2

    :cond_3
    const/16 v2, 0x57

    if-ne v0, v2, :cond_6

    const/4 p2, 0x3

    if-ne p4, p2, :cond_5

    iput-boolean v5, p0, Lc9/a;->q:Z

    const/16 p2, 0x1f

    if-gt p3, p2, :cond_4

    invoke-virtual {p0, p4}, Lc9/a;->q(I)Ljava/util/TreeSet;

    move-result-object p2

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    invoke-virtual {p2, p3}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    add-int/2addr p1, v5

    return p1

    :cond_4
    new-instance p2, Ljava/text/ParseException;

    const-string p3, "The \'W\' option does not make sense with values larger than 31 (max number of days in a month)"

    invoke-direct {p2, p3, p1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p2

    :cond_5
    new-instance p2, Ljava/text/ParseException;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    const-string p4, "\'W\' option is not valid here. (pos="

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-direct {p2, p3, p1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p2

    :cond_6
    const/16 v2, 0x23

    if-ne v0, v2, :cond_9

    if-ne p4, v4, :cond_8

    add-int/2addr p1, v5

    :try_start_0
    invoke-virtual {p2, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p2

    iput p2, p0, Lc9/a;->o:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-lt p2, v5, :cond_7

    if-gt p2, v4, :cond_7

    invoke-virtual {p0, p4}, Lc9/a;->q(I)Ljava/util/TreeSet;

    move-result-object p2

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    invoke-virtual {p2, p3}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    add-int/2addr p1, v5

    return p1

    :cond_7
    :try_start_1
    new-instance p2, Ljava/lang/Exception;

    invoke-direct {p2}, Ljava/lang/Exception;-><init>()V

    throw p2
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    :catch_0
    new-instance p2, Ljava/text/ParseException;

    const-string p3, "A numeric value between 1 and 5 must follow the \'#\' option"

    invoke-direct {p2, p3, p1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p2

    :cond_8
    new-instance p2, Ljava/text/ParseException;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    const-string p4, "\'#\' option is not valid here. (pos="

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-direct {p2, p3, p1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p2

    :cond_9
    const/16 v2, 0x2d

    const/16 v3, 0x2f

    const/16 v4, 0x39

    const/16 v6, 0x30

    if-ne v0, v2, :cond_f

    add-int/2addr p1, v5

    invoke-virtual {p2, p1}, Ljava/lang/String;->charAt(I)C

    move-result v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    add-int/2addr p1, v5

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v1

    if-lt p1, v1, :cond_a

    invoke-virtual {p0, p3, v0, v5, p4}, Lc9/a;->c(IIII)V

    return p1

    :cond_a
    invoke-virtual {p2, p1}, Ljava/lang/String;->charAt(I)C

    move-result v1

    if-lt v1, v6, :cond_b

    if-gt v1, v4, :cond_b

    invoke-virtual {p0, v0, p2, p1}, Lc9/a;->u(ILjava/lang/String;I)Lc9/b;

    move-result-object p1

    iget v0, p1, Lc9/b;->a:I

    iget p1, p1, Lc9/b;->b:I

    :cond_b
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v1

    if-ge p1, v1, :cond_e

    invoke-virtual {p2, p1}, Ljava/lang/String;->charAt(I)C

    move-result v1

    if-ne v1, v3, :cond_e

    add-int/2addr p1, v5

    invoke-virtual {p2, p1}, Ljava/lang/String;->charAt(I)C

    move-result v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v1

    add-int/2addr p1, v5

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v2

    if-lt p1, v2, :cond_c

    invoke-virtual {p0, p3, v0, v1, p4}, Lc9/a;->c(IIII)V

    return p1

    :cond_c
    invoke-virtual {p2, p1}, Ljava/lang/String;->charAt(I)C

    move-result v2

    if-lt v2, v6, :cond_d

    if-gt v2, v4, :cond_d

    invoke-virtual {p0, v1, p2, p1}, Lc9/a;->u(ILjava/lang/String;I)Lc9/b;

    move-result-object p1

    iget p2, p1, Lc9/b;->a:I

    invoke-virtual {p0, p3, v0, p2, p4}, Lc9/a;->c(IIII)V

    iget p1, p1, Lc9/b;->b:I

    return p1

    :cond_d
    invoke-virtual {p0, p3, v0, v1, p4}, Lc9/a;->c(IIII)V

    return p1

    :cond_e
    invoke-virtual {p0, p3, v0, v5, p4}, Lc9/a;->c(IIII)V

    return p1

    :cond_f
    if-ne v0, v3, :cond_13

    add-int/lit8 v0, p1, 0x1

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v2

    if-ge v0, v2, :cond_12

    invoke-virtual {p2, v0}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v3, 0x20

    if-eq v2, v3, :cond_12

    invoke-virtual {p2, v0}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v3, 0x9

    if-eq v2, v3, :cond_12

    invoke-virtual {p2, v0}, Ljava/lang/String;->charAt(I)C

    move-result p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p1

    add-int/2addr v0, v5

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v2

    if-lt v0, v2, :cond_10

    invoke-direct {p0, p1, p4, v0}, Lc9/a;->e(III)V

    invoke-virtual {p0, p3, v1, p1, p4}, Lc9/a;->c(IIII)V

    return v0

    :cond_10
    invoke-virtual {p2, v0}, Ljava/lang/String;->charAt(I)C

    move-result v2

    if-lt v2, v6, :cond_11

    if-gt v2, v4, :cond_11

    invoke-virtual {p0, p1, p2, v0}, Lc9/a;->u(ILjava/lang/String;I)Lc9/b;

    move-result-object p1

    iget p2, p1, Lc9/b;->a:I

    invoke-direct {p0, p2, p4, v0}, Lc9/a;->e(III)V

    invoke-virtual {p0, p3, v1, p2, p4}, Lc9/a;->c(IIII)V

    iget p1, p1, Lc9/b;->b:I

    return p1

    :cond_11
    new-instance p1, Ljava/text/ParseException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "Unexpected character \'"

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const-string p3, "\' after \'/\'"

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2, v0}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p1

    :cond_12
    new-instance p2, Ljava/text/ParseException;

    const-string p3, "\'/\' must be followed by an integer."

    invoke-direct {p2, p3, p1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p2

    :cond_13
    const/4 p2, 0x0

    invoke-virtual {p0, p3, v1, p2, p4}, Lc9/a;->c(IIII)V

    add-int/2addr p1, v5

    return p1
.end method

.method protected h(ILjava/lang/String;)I
    .locals 2

    :goto_0
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v0

    if-ge p1, v0, :cond_1

    invoke-virtual {p2, p1}, Ljava/lang/String;->charAt(I)C

    move-result v0

    const/16 v1, 0x20

    if-ne v0, v1, :cond_0

    invoke-virtual {p2, p1}, Ljava/lang/String;->charAt(I)C

    move-result v0

    const/16 v1, 0x9

    if-eq v0, v1, :cond_1

    :cond_0
    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :cond_1
    return p1
.end method

.method public i()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc9/a;->e:Ljava/lang/String;

    return-object v0
.end method

.method protected j(Ljava/lang/String;)I
    .locals 1

    sget-object v0, Lc9/a;->w:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    if-nez p1, :cond_0

    const/4 p1, -0x1

    return p1

    :cond_0
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    return p1
.end method

.method protected k(II)I
    .locals 2

    const/16 v0, 0x1e

    const/16 v1, 0x1f

    packed-switch p1, :pswitch_data_0

    new-instance p2, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Illegal month number: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :pswitch_0
    return v1

    :pswitch_1
    return v0

    :pswitch_2
    return v1

    :pswitch_3
    return v0

    :pswitch_4
    return v1

    :pswitch_5
    return v0

    :pswitch_6
    return v1

    :pswitch_7
    return v0

    :pswitch_8
    return v1

    :pswitch_9
    invoke-virtual {p0, p2}, Lc9/a;->v(I)Z

    move-result p1

    if-eqz p1, :cond_0

    const/16 p1, 0x1d

    goto :goto_0

    :cond_0
    const/16 p1, 0x1c

    :goto_0
    return p1

    :pswitch_a
    return v1

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method protected l(Ljava/lang/String;)I
    .locals 1

    sget-object v0, Lc9/a;->v:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    if-nez p1, :cond_0

    const/4 p1, -0x1

    return p1

    :cond_0
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    return p1
.end method

.method public n(Ljava/util/Date;)Ljava/util/Date;
    .locals 0

    invoke-virtual {p0, p1}, Lc9/a;->r(Ljava/util/Date;)Ljava/util/Date;

    move-result-object p1

    return-object p1
.end method

.method protected p(Ljava/lang/String;I)I
    .locals 1

    invoke-virtual {p0, p2, p1}, Lc9/a;->h(ILjava/lang/String;)I

    move-result v0

    invoke-virtual {p1, p2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p1

    return p1
.end method

.method q(I)Ljava/util/TreeSet;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/TreeSet<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    packed-switch p1, :pswitch_data_0

    const/4 p1, 0x0

    return-object p1

    :pswitch_0
    iget-object p1, p0, Lc9/a;->m:Ljava/util/TreeSet;

    return-object p1

    :pswitch_1
    iget-object p1, p0, Lc9/a;->l:Ljava/util/TreeSet;

    return-object p1

    :pswitch_2
    iget-object p1, p0, Lc9/a;->k:Ljava/util/TreeSet;

    return-object p1

    :pswitch_3
    iget-object p1, p0, Lc9/a;->j:Ljava/util/TreeSet;

    return-object p1

    :pswitch_4
    iget-object p1, p0, Lc9/a;->i:Ljava/util/TreeSet;

    return-object p1

    :pswitch_5
    iget-object p1, p0, Lc9/a;->h:Ljava/util/TreeSet;

    return-object p1

    :pswitch_6
    iget-object p1, p0, Lc9/a;->g:Ljava/util/TreeSet;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public r(Ljava/util/Date;)Ljava/util/Date;
    .locals 17

    move-object/from16 v0, p0

    new-instance v1, Ljava/util/GregorianCalendar;

    invoke-virtual/range {p0 .. p0}, Lc9/a;->t()Ljava/util/TimeZone;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/util/GregorianCalendar;-><init>(Ljava/util/TimeZone;)V

    new-instance v2, Ljava/util/Date;

    invoke-virtual/range {p1 .. p1}, Ljava/util/Date;->getTime()J

    move-result-wide v3

    const-wide/16 v5, 0x3e8

    add-long/2addr v3, v5

    invoke-direct {v2, v3, v4}, Ljava/util/Date;-><init>(J)V

    invoke-virtual {v1, v2}, Ljava/util/Calendar;->setTime(Ljava/util/Date;)V

    const/16 v3, 0xe

    const/4 v4, 0x0

    invoke-virtual {v1, v3, v4}, Ljava/util/Calendar;->set(II)V

    const/4 v3, 0x1

    const/4 v5, 0x0

    :goto_0
    if-nez v5, :cond_32

    invoke-virtual {v1, v3}, Ljava/util/Calendar;->get(I)I

    move-result v6

    const/16 v7, 0xbb7

    const/4 v8, 0x0

    if-le v6, v7, :cond_0

    return-object v8

    :cond_0
    const/16 v6, 0xd

    invoke-virtual {v1, v6}, Ljava/util/Calendar;->get(I)I

    move-result v7

    const/16 v9, 0xc

    invoke-virtual {v1, v9}, Ljava/util/Calendar;->get(I)I

    move-result v10

    iget-object v11, v0, Lc9/a;->g:Ljava/util/TreeSet;

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v11, v7}, Ljava/util/TreeSet;->tailSet(Ljava/lang/Object;)Ljava/util/SortedSet;

    move-result-object v7

    if-eqz v7, :cond_1

    invoke-interface {v7}, Ljava/util/Set;->size()I

    move-result v11

    if-eqz v11, :cond_1

    invoke-interface {v7}, Ljava/util/SortedSet;->first()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Integer;

    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v7

    goto :goto_1

    :cond_1
    iget-object v7, v0, Lc9/a;->g:Ljava/util/TreeSet;

    invoke-virtual {v7}, Ljava/util/TreeSet;->first()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Integer;

    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v7

    add-int/2addr v10, v3

    invoke-virtual {v1, v9, v10}, Ljava/util/Calendar;->set(II)V

    :goto_1
    invoke-virtual {v1, v6, v7}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v1, v9}, Ljava/util/Calendar;->get(I)I

    move-result v10

    const/16 v11, 0xb

    invoke-virtual {v1, v11}, Ljava/util/Calendar;->get(I)I

    move-result v12

    iget-object v13, v0, Lc9/a;->h:Ljava/util/TreeSet;

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-virtual {v13, v14}, Ljava/util/TreeSet;->tailSet(Ljava/lang/Object;)Ljava/util/SortedSet;

    move-result-object v13

    if-eqz v13, :cond_2

    invoke-interface {v13}, Ljava/util/Set;->size()I

    move-result v15

    if-eqz v15, :cond_2

    invoke-interface {v13}, Ljava/util/SortedSet;->first()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/Integer;

    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v13

    goto :goto_2

    :cond_2
    iget-object v10, v0, Lc9/a;->h:Ljava/util/TreeSet;

    invoke-virtual {v10}, Ljava/util/TreeSet;->first()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Integer;

    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v13

    add-int/lit8 v12, v12, 0x1

    const/4 v10, -0x1

    :goto_2
    if-eq v13, v10, :cond_3

    invoke-virtual {v1, v6, v4}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v1, v9, v13}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v0, v1, v12}, Lc9/a;->x(Ljava/util/Calendar;I)V

    :goto_3
    const/4 v7, 0x0

    goto/16 :goto_1c

    :cond_3
    invoke-virtual {v1, v9, v13}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v1, v11}, Ljava/util/Calendar;->get(I)I

    move-result v10

    const/4 v12, 0x5

    invoke-virtual {v1, v12}, Ljava/util/Calendar;->get(I)I

    move-result v15

    iget-object v14, v0, Lc9/a;->i:Ljava/util/TreeSet;

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v14, v8}, Ljava/util/TreeSet;->tailSet(Ljava/lang/Object;)Ljava/util/SortedSet;

    move-result-object v8

    if-eqz v8, :cond_4

    invoke-interface {v8}, Ljava/util/Set;->size()I

    move-result v14

    if-eqz v14, :cond_4

    invoke-interface {v8}, Ljava/util/SortedSet;->first()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Integer;

    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v8

    goto :goto_4

    :cond_4
    iget-object v8, v0, Lc9/a;->i:Ljava/util/TreeSet;

    invoke-virtual {v8}, Ljava/util/TreeSet;->first()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Integer;

    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v8

    add-int/lit8 v15, v15, 0x1

    const/4 v10, -0x1

    :goto_4
    if-eq v8, v10, :cond_5

    invoke-virtual {v1, v6, v4}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v1, v9, v4}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v1, v12, v15}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v0, v1, v8}, Lc9/a;->x(Ljava/util/Calendar;I)V

    goto :goto_3

    :cond_5
    invoke-virtual {v1, v11, v8}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v1, v12}, Ljava/util/Calendar;->get(I)I

    move-result v10

    const/4 v14, 0x2

    invoke-virtual {v1, v14}, Ljava/util/Calendar;->get(I)I

    move-result v15

    add-int/2addr v15, v3

    iget-object v14, v0, Lc9/a;->j:Ljava/util/TreeSet;

    sget-object v12, Lc9/a;->u:Ljava/lang/Integer;

    invoke-virtual {v14, v12}, Ljava/util/TreeSet;->contains(Ljava/lang/Object;)Z

    move-result v14

    xor-int/2addr v14, v3

    iget-object v11, v0, Lc9/a;->l:Ljava/util/TreeSet;

    invoke-virtual {v11, v12}, Ljava/util/TreeSet;->contains(Ljava/lang/Object;)Z

    move-result v11

    xor-int/2addr v11, v3

    const/4 v12, 0x7

    if-eqz v14, :cond_18

    if-nez v11, :cond_18

    iget-object v11, v0, Lc9/a;->j:Ljava/util/TreeSet;

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-virtual {v11, v14}, Ljava/util/TreeSet;->tailSet(Ljava/lang/Object;)Ljava/util/SortedSet;

    move-result-object v11

    iget-boolean v14, v0, Lc9/a;->p:Z

    if-eqz v14, :cond_e

    iget-boolean v11, v0, Lc9/a;->q:Z

    if-nez v11, :cond_8

    invoke-virtual {v1, v3}, Ljava/util/Calendar;->get(I)I

    move-result v7

    invoke-virtual {v0, v15, v7}, Lc9/a;->k(II)I

    move-result v7

    iget v8, v0, Lc9/a;->r:I

    sub-int/2addr v7, v8

    if-le v10, v7, :cond_7

    add-int/lit8 v7, v15, 0x1

    if-le v7, v9, :cond_6

    const/16 v15, 0xd05

    invoke-virtual {v1, v3, v3}, Ljava/util/Calendar;->add(II)V

    const/16 v7, 0xd05

    const/4 v15, 0x1

    goto :goto_5

    :cond_6
    move/from16 v16, v15

    move v15, v7

    move/from16 v7, v16

    :goto_5
    move v4, v10

    const/4 v10, 0x1

    goto/16 :goto_d

    :cond_7
    move v4, v10

    move v10, v7

    move v7, v15

    goto/16 :goto_d

    :cond_8
    invoke-virtual {v1, v3}, Ljava/util/Calendar;->get(I)I

    move-result v11

    invoke-virtual {v0, v15, v11}, Lc9/a;->k(II)I

    move-result v11

    iget v14, v0, Lc9/a;->r:I

    sub-int/2addr v11, v14

    invoke-virtual/range {p0 .. p0}, Lc9/a;->t()Ljava/util/TimeZone;

    move-result-object v14

    invoke-static {v14}, Ljava/util/Calendar;->getInstance(Ljava/util/TimeZone;)Ljava/util/Calendar;

    move-result-object v14

    invoke-virtual {v14, v6, v4}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v14, v9, v4}, Ljava/util/Calendar;->set(II)V

    const/16 v9, 0xb

    invoke-virtual {v14, v9, v4}, Ljava/util/Calendar;->set(II)V

    const/4 v9, 0x5

    invoke-virtual {v14, v9, v11}, Ljava/util/Calendar;->set(II)V

    add-int/lit8 v9, v15, -0x1

    const/4 v4, 0x2

    invoke-virtual {v14, v4, v9}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v1, v3}, Ljava/util/Calendar;->get(I)I

    move-result v4

    invoke-virtual {v14, v3, v4}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v1, v3}, Ljava/util/Calendar;->get(I)I

    move-result v4

    invoke-virtual {v0, v15, v4}, Lc9/a;->k(II)I

    move-result v4

    invoke-virtual {v14, v12}, Ljava/util/Calendar;->get(I)I

    move-result v6

    if-ne v6, v12, :cond_9

    if-ne v11, v3, :cond_9

    add-int/lit8 v11, v11, 0x2

    goto :goto_6

    :cond_9
    if-ne v6, v12, :cond_b

    add-int/lit8 v11, v11, -0x1

    :cond_a
    :goto_6
    const/16 v4, 0xd

    goto :goto_7

    :cond_b
    if-ne v6, v3, :cond_c

    if-ne v11, v4, :cond_c

    add-int/lit8 v11, v11, -0x2

    goto :goto_6

    :cond_c
    if-ne v6, v3, :cond_a

    add-int/lit8 v11, v11, 0x1

    goto :goto_6

    :goto_7
    invoke-virtual {v14, v4, v7}, Ljava/util/Calendar;->set(II)V

    const/16 v4, 0xc

    invoke-virtual {v14, v4, v13}, Ljava/util/Calendar;->set(II)V

    const/16 v4, 0xb

    invoke-virtual {v14, v4, v8}, Ljava/util/Calendar;->set(II)V

    const/4 v4, 0x5

    invoke-virtual {v14, v4, v11}, Ljava/util/Calendar;->set(II)V

    const/4 v4, 0x2

    invoke-virtual {v14, v4, v9}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v14}, Ljava/util/Calendar;->getTime()Ljava/util/Date;

    move-result-object v4

    invoke-virtual {v4, v2}, Ljava/util/Date;->before(Ljava/util/Date;)Z

    move-result v4

    if-eqz v4, :cond_d

    add-int/lit8 v4, v15, 0x1

    const/4 v11, 0x1

    goto :goto_8

    :cond_d
    move v4, v15

    :goto_8
    move v7, v15

    move v15, v4

    move v4, v10

    move v10, v11

    goto/16 :goto_d

    :cond_e
    iget-boolean v4, v0, Lc9/a;->q:Z

    if-eqz v4, :cond_13

    iget-object v4, v0, Lc9/a;->j:Ljava/util/TreeSet;

    invoke-virtual {v4}, Ljava/util/TreeSet;->first()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    invoke-virtual/range {p0 .. p0}, Lc9/a;->t()Ljava/util/TimeZone;

    move-result-object v6

    invoke-static {v6}, Ljava/util/Calendar;->getInstance(Ljava/util/TimeZone;)Ljava/util/Calendar;

    move-result-object v6

    const/16 v9, 0xd

    const/4 v11, 0x0

    invoke-virtual {v6, v9, v11}, Ljava/util/Calendar;->set(II)V

    const/16 v9, 0xc

    invoke-virtual {v6, v9, v11}, Ljava/util/Calendar;->set(II)V

    const/16 v9, 0xb

    invoke-virtual {v6, v9, v11}, Ljava/util/Calendar;->set(II)V

    const/4 v9, 0x5

    invoke-virtual {v6, v9, v4}, Ljava/util/Calendar;->set(II)V

    add-int/lit8 v9, v15, -0x1

    const/4 v11, 0x2

    invoke-virtual {v6, v11, v9}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v1, v3}, Ljava/util/Calendar;->get(I)I

    move-result v11

    invoke-virtual {v6, v3, v11}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v1, v3}, Ljava/util/Calendar;->get(I)I

    move-result v11

    invoke-virtual {v0, v15, v11}, Lc9/a;->k(II)I

    move-result v11

    invoke-virtual {v6, v12}, Ljava/util/Calendar;->get(I)I

    move-result v14

    if-ne v14, v12, :cond_f

    if-ne v4, v3, :cond_f

    add-int/lit8 v4, v4, 0x2

    goto :goto_9

    :cond_f
    if-ne v14, v12, :cond_11

    add-int/lit8 v4, v4, -0x1

    :cond_10
    :goto_9
    const/16 v11, 0xd

    goto :goto_a

    :cond_11
    if-ne v14, v3, :cond_12

    if-ne v4, v11, :cond_12

    add-int/lit8 v4, v4, -0x2

    goto :goto_9

    :cond_12
    if-ne v14, v3, :cond_10

    add-int/lit8 v4, v4, 0x1

    goto :goto_9

    :goto_a
    invoke-virtual {v6, v11, v7}, Ljava/util/Calendar;->set(II)V

    const/16 v7, 0xc

    invoke-virtual {v6, v7, v13}, Ljava/util/Calendar;->set(II)V

    const/16 v7, 0xb

    invoke-virtual {v6, v7, v8}, Ljava/util/Calendar;->set(II)V

    const/4 v7, 0x5

    invoke-virtual {v6, v7, v4}, Ljava/util/Calendar;->set(II)V

    const/4 v7, 0x2

    invoke-virtual {v6, v7, v9}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v6}, Ljava/util/Calendar;->getTime()Ljava/util/Date;

    move-result-object v6

    invoke-virtual {v6, v2}, Ljava/util/Date;->before(Ljava/util/Date;)Z

    move-result v6

    if-eqz v6, :cond_14

    goto :goto_b

    :cond_13
    if-eqz v11, :cond_15

    invoke-interface {v11}, Ljava/util/Set;->size()I

    move-result v4

    if-eqz v4, :cond_15

    invoke-interface {v11}, Ljava/util/SortedSet;->first()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    invoke-virtual {v1, v3}, Ljava/util/Calendar;->get(I)I

    move-result v6

    invoke-virtual {v0, v15, v6}, Lc9/a;->k(II)I

    move-result v6

    if-le v4, v6, :cond_14

    :goto_b
    iget-object v4, v0, Lc9/a;->j:Ljava/util/TreeSet;

    invoke-virtual {v4}, Ljava/util/TreeSet;->first()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    add-int/lit8 v6, v15, 0x1

    goto :goto_c

    :cond_14
    move v6, v15

    :goto_c
    move v7, v15

    move v15, v6

    move/from16 v16, v10

    move v10, v4

    move/from16 v4, v16

    goto :goto_d

    :cond_15
    iget-object v4, v0, Lc9/a;->j:Ljava/util/TreeSet;

    invoke-virtual {v4}, Ljava/util/TreeSet;->first()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    add-int/lit8 v6, v15, 0x1

    move v10, v4

    move v7, v15

    const/4 v4, -0x1

    move v15, v6

    :goto_d
    if-ne v10, v4, :cond_17

    if-eq v15, v7, :cond_16

    goto :goto_f

    :cond_16
    :goto_e
    const/4 v12, 0x5

    const/4 v13, 0x2

    goto/16 :goto_1a

    :cond_17
    :goto_f
    const/16 v4, 0xd

    const/4 v6, 0x0

    invoke-virtual {v1, v4, v6}, Ljava/util/Calendar;->set(II)V

    const/16 v4, 0xc

    invoke-virtual {v1, v4, v6}, Ljava/util/Calendar;->set(II)V

    const/16 v4, 0xb

    invoke-virtual {v1, v4, v6}, Ljava/util/Calendar;->set(II)V

    const/4 v4, 0x5

    invoke-virtual {v1, v4, v10}, Ljava/util/Calendar;->set(II)V

    :goto_10
    add-int/lit8 v15, v15, -0x1

    :goto_11
    const/4 v4, 0x2

    invoke-virtual {v1, v4, v15}, Ljava/util/Calendar;->set(II)V

    goto/16 :goto_3

    :cond_18
    if-eqz v11, :cond_31

    if-nez v14, :cond_31

    iget-boolean v4, v0, Lc9/a;->n:Z

    if-eqz v4, :cond_1e

    iget-object v4, v0, Lc9/a;->l:Ljava/util/TreeSet;

    invoke-virtual {v4}, Ljava/util/TreeSet;->first()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    invoke-virtual {v1, v12}, Ljava/util/Calendar;->get(I)I

    move-result v6

    if-ge v6, v4, :cond_19

    sub-int v7, v4, v6

    goto :goto_12

    :cond_19
    const/4 v7, 0x0

    :goto_12
    if-le v6, v4, :cond_1a

    rsub-int/lit8 v6, v6, 0x7

    add-int v7, v4, v6

    :cond_1a
    invoke-virtual {v1, v3}, Ljava/util/Calendar;->get(I)I

    move-result v4

    invoke-virtual {v0, v15, v4}, Lc9/a;->k(II)I

    move-result v4

    add-int v6, v10, v7

    if-le v6, v4, :cond_1b

    const/16 v6, 0xd

    const/4 v8, 0x0

    invoke-virtual {v1, v6, v8}, Ljava/util/Calendar;->set(II)V

    const/16 v4, 0xc

    invoke-virtual {v1, v4, v8}, Ljava/util/Calendar;->set(II)V

    const/16 v4, 0xb

    invoke-virtual {v1, v4, v8}, Ljava/util/Calendar;->set(II)V

    const/4 v4, 0x5

    invoke-virtual {v1, v4, v3}, Ljava/util/Calendar;->set(II)V

    goto :goto_11

    :cond_1b
    :goto_13
    add-int v6, v10, v7

    add-int/lit8 v8, v6, 0x7

    if-gt v8, v4, :cond_1c

    add-int/lit8 v7, v7, 0x7

    goto :goto_13

    :cond_1c
    if-lez v7, :cond_1d

    const/16 v4, 0xd

    const/4 v7, 0x0

    invoke-virtual {v1, v4, v7}, Ljava/util/Calendar;->set(II)V

    const/16 v4, 0xc

    invoke-virtual {v1, v4, v7}, Ljava/util/Calendar;->set(II)V

    const/16 v4, 0xb

    invoke-virtual {v1, v4, v7}, Ljava/util/Calendar;->set(II)V

    const/4 v4, 0x5

    invoke-virtual {v1, v4, v6}, Ljava/util/Calendar;->set(II)V

    goto :goto_10

    :cond_1d
    move v10, v6

    goto/16 :goto_e

    :cond_1e
    iget v4, v0, Lc9/a;->o:I

    if-eqz v4, :cond_26

    iget-object v4, v0, Lc9/a;->l:Ljava/util/TreeSet;

    invoke-virtual {v4}, Ljava/util/TreeSet;->first()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    invoke-virtual {v1, v12}, Ljava/util/Calendar;->get(I)I

    move-result v6

    if-ge v6, v4, :cond_1f

    sub-int/2addr v4, v6

    goto :goto_14

    :cond_1f
    if-le v6, v4, :cond_20

    rsub-int/lit8 v6, v6, 0x7

    add-int/2addr v4, v6

    goto :goto_14

    :cond_20
    const/4 v4, 0x0

    :goto_14
    if-lez v4, :cond_21

    const/4 v6, 0x1

    goto :goto_15

    :cond_21
    const/4 v6, 0x0

    :goto_15
    add-int/2addr v10, v4

    div-int/lit8 v4, v10, 0x7

    rem-int/lit8 v7, v10, 0x7

    if-lez v7, :cond_22

    add-int/lit8 v4, v4, 0x1

    :cond_22
    iget v7, v0, Lc9/a;->o:I

    sub-int/2addr v7, v4

    mul-int/lit8 v7, v7, 0x7

    add-int/2addr v10, v7

    if-ltz v7, :cond_25

    invoke-virtual {v1, v3}, Ljava/util/Calendar;->get(I)I

    move-result v4

    invoke-virtual {v0, v15, v4}, Lc9/a;->k(II)I

    move-result v4

    if-le v10, v4, :cond_23

    goto :goto_16

    :cond_23
    if-gtz v7, :cond_24

    if-eqz v6, :cond_16

    :cond_24
    const/16 v4, 0xd

    const/4 v6, 0x0

    invoke-virtual {v1, v4, v6}, Ljava/util/Calendar;->set(II)V

    const/16 v7, 0xc

    invoke-virtual {v1, v7, v6}, Ljava/util/Calendar;->set(II)V

    const/16 v8, 0xb

    invoke-virtual {v1, v8, v6}, Ljava/util/Calendar;->set(II)V

    const/4 v9, 0x5

    invoke-virtual {v1, v9, v10}, Ljava/util/Calendar;->set(II)V

    add-int/lit8 v15, v15, -0x1

    const/4 v10, 0x2

    goto :goto_17

    :cond_25
    :goto_16
    const/16 v4, 0xd

    const/4 v6, 0x0

    const/16 v7, 0xc

    const/16 v8, 0xb

    const/4 v9, 0x5

    const/4 v10, 0x2

    invoke-virtual {v1, v4, v6}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v1, v7, v6}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v1, v8, v6}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v1, v9, v3}, Ljava/util/Calendar;->set(II)V

    :goto_17
    invoke-virtual {v1, v10, v15}, Ljava/util/Calendar;->set(II)V

    goto/16 :goto_3

    :cond_26
    invoke-virtual {v1, v12}, Ljava/util/Calendar;->get(I)I

    move-result v4

    iget-object v6, v0, Lc9/a;->l:Ljava/util/TreeSet;

    invoke-virtual {v6}, Ljava/util/TreeSet;->first()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    iget-object v7, v0, Lc9/a;->l:Ljava/util/TreeSet;

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/util/TreeSet;->tailSet(Ljava/lang/Object;)Ljava/util/SortedSet;

    move-result-object v7

    if-eqz v7, :cond_27

    invoke-interface {v7}, Ljava/util/Set;->size()I

    move-result v8

    if-lez v8, :cond_27

    invoke-interface {v7}, Ljava/util/SortedSet;->first()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    :cond_27
    if-ge v4, v6, :cond_28

    sub-int v7, v6, v4

    goto :goto_18

    :cond_28
    const/4 v7, 0x0

    :goto_18
    if-le v4, v6, :cond_29

    rsub-int/lit8 v4, v4, 0x7

    add-int v7, v6, v4

    :cond_29
    invoke-virtual {v1, v3}, Ljava/util/Calendar;->get(I)I

    move-result v4

    invoke-virtual {v0, v15, v4}, Lc9/a;->k(II)I

    move-result v4

    add-int v6, v10, v7

    if-le v6, v4, :cond_2a

    const/16 v4, 0xd

    const/4 v8, 0x0

    invoke-virtual {v1, v4, v8}, Ljava/util/Calendar;->set(II)V

    const/16 v9, 0xc

    invoke-virtual {v1, v9, v8}, Ljava/util/Calendar;->set(II)V

    const/16 v11, 0xb

    invoke-virtual {v1, v11, v8}, Ljava/util/Calendar;->set(II)V

    const/4 v12, 0x5

    invoke-virtual {v1, v12, v3}, Ljava/util/Calendar;->set(II)V

    const/4 v13, 0x2

    :goto_19
    invoke-virtual {v1, v13, v15}, Ljava/util/Calendar;->set(II)V

    goto/16 :goto_3

    :cond_2a
    const/16 v4, 0xd

    const/4 v8, 0x0

    const/16 v9, 0xc

    const/16 v11, 0xb

    const/4 v12, 0x5

    const/4 v13, 0x2

    if-lez v7, :cond_2b

    invoke-virtual {v1, v4, v8}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v1, v9, v8}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v1, v11, v8}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v1, v12, v6}, Ljava/util/Calendar;->set(II)V

    add-int/lit8 v15, v15, -0x1

    goto :goto_19

    :cond_2b
    :goto_1a
    invoke-virtual {v1, v12, v10}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v1, v13}, Ljava/util/Calendar;->get(I)I

    move-result v4

    add-int/2addr v4, v3

    invoke-virtual {v1, v3}, Ljava/util/Calendar;->get(I)I

    move-result v6

    sget v7, Lc9/a;->x:I

    if-le v6, v7, :cond_2c

    const/4 v7, 0x0

    return-object v7

    :cond_2c
    iget-object v7, v0, Lc9/a;->k:Ljava/util/TreeSet;

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/util/TreeSet;->tailSet(Ljava/lang/Object;)Ljava/util/SortedSet;

    move-result-object v7

    if-eqz v7, :cond_2d

    invoke-interface {v7}, Ljava/util/Set;->size()I

    move-result v8

    if-eqz v8, :cond_2d

    invoke-interface {v7}, Ljava/util/SortedSet;->first()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Integer;

    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v7

    move v14, v4

    goto :goto_1b

    :cond_2d
    iget-object v4, v0, Lc9/a;->k:Ljava/util/TreeSet;

    invoke-virtual {v4}, Ljava/util/TreeSet;->first()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v7

    add-int/lit8 v6, v6, 0x1

    const/4 v14, -0x1

    :goto_1b
    if-eq v7, v14, :cond_2e

    const/16 v4, 0xd

    const/4 v8, 0x0

    invoke-virtual {v1, v4, v8}, Ljava/util/Calendar;->set(II)V

    const/16 v4, 0xc

    invoke-virtual {v1, v4, v8}, Ljava/util/Calendar;->set(II)V

    const/16 v4, 0xb

    invoke-virtual {v1, v4, v8}, Ljava/util/Calendar;->set(II)V

    const/4 v4, 0x5

    invoke-virtual {v1, v4, v3}, Ljava/util/Calendar;->set(II)V

    add-int/lit8 v7, v7, -0x1

    const/4 v4, 0x2

    invoke-virtual {v1, v4, v7}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v1, v3, v6}, Ljava/util/Calendar;->set(II)V

    goto/16 :goto_3

    :cond_2e
    const/4 v4, 0x2

    add-int/lit8 v7, v7, -0x1

    invoke-virtual {v1, v4, v7}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v1, v3}, Ljava/util/Calendar;->get(I)I

    move-result v4

    iget-object v6, v0, Lc9/a;->m:Ljava/util/TreeSet;

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/util/TreeSet;->tailSet(Ljava/lang/Object;)Ljava/util/SortedSet;

    move-result-object v6

    if-eqz v6, :cond_30

    invoke-interface {v6}, Ljava/util/Set;->size()I

    move-result v7

    if-eqz v7, :cond_30

    invoke-interface {v6}, Ljava/util/SortedSet;->first()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    if-eq v6, v4, :cond_2f

    const/16 v4, 0xd

    const/4 v7, 0x0

    invoke-virtual {v1, v4, v7}, Ljava/util/Calendar;->set(II)V

    const/16 v4, 0xc

    invoke-virtual {v1, v4, v7}, Ljava/util/Calendar;->set(II)V

    const/16 v4, 0xb

    invoke-virtual {v1, v4, v7}, Ljava/util/Calendar;->set(II)V

    const/4 v4, 0x5

    invoke-virtual {v1, v4, v3}, Ljava/util/Calendar;->set(II)V

    const/4 v4, 0x2

    invoke-virtual {v1, v4, v7}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v1, v3, v6}, Ljava/util/Calendar;->set(II)V

    :goto_1c
    const/4 v4, 0x0

    goto/16 :goto_0

    :cond_2f
    const/4 v7, 0x0

    invoke-virtual {v1, v3, v6}, Ljava/util/Calendar;->set(II)V

    const/4 v4, 0x0

    const/4 v5, 0x1

    goto/16 :goto_0

    :cond_30
    const/4 v1, 0x0

    return-object v1

    :cond_31
    new-instance v1, Ljava/lang/UnsupportedOperationException;

    const-string v2, "Support for specifying both a day-of-week AND a day-of-month parameter is not implemented."

    invoke-direct {v1, v2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_32
    invoke-virtual {v1}, Ljava/util/Calendar;->getTime()Ljava/util/Date;

    move-result-object v1

    return-object v1
.end method

.method public t()Ljava/util/TimeZone;
    .locals 1

    iget-object v0, p0, Lc9/a;->f:Ljava/util/TimeZone;

    if-nez v0, :cond_0

    invoke-static {}, Ljava/util/TimeZone;->getDefault()Ljava/util/TimeZone;

    move-result-object v0

    iput-object v0, p0, Lc9/a;->f:Ljava/util/TimeZone;

    :cond_0
    iget-object v0, p0, Lc9/a;->f:Ljava/util/TimeZone;

    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc9/a;->e:Ljava/lang/String;

    return-object v0
.end method

.method protected u(ILjava/lang/String;I)Lc9/b;
    .locals 2

    invoke-virtual {p2, p3}, Ljava/lang/String;->charAt(I)C

    move-result v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    :goto_0
    const/16 p1, 0x30

    if-lt v0, p1, :cond_1

    const/16 p1, 0x39

    if-gt v0, p1, :cond_1

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    add-int/lit8 p3, p3, 0x1

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result p1

    if-lt p3, p1, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p2, p3}, Ljava/lang/String;->charAt(I)C

    move-result v0

    goto :goto_0

    :cond_1
    :goto_1
    new-instance p1, Lc9/b;

    invoke-direct {p1}, Lc9/b;-><init>()V

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result p2

    if-ge p3, p2, :cond_2

    goto :goto_2

    :cond_2
    add-int/lit8 p3, p3, 0x1

    :goto_2
    iput p3, p1, Lc9/b;->b:I

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p2

    iput p2, p1, Lc9/b;->a:I

    return-object p1
.end method

.method protected v(I)Z
    .locals 1

    rem-int/lit8 v0, p1, 0x4

    if-nez v0, :cond_0

    rem-int/lit8 v0, p1, 0x64

    if-nez v0, :cond_1

    :cond_0
    rem-int/lit16 p1, p1, 0x190

    if-nez p1, :cond_2

    :cond_1
    const/4 p1, 0x1

    goto :goto_0

    :cond_2
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method protected x(Ljava/util/Calendar;I)V
    .locals 2

    const/16 v0, 0xb

    invoke-virtual {p1, v0, p2}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {p1, v0}, Ljava/util/Calendar;->get(I)I

    move-result v1

    if-eq v1, p2, :cond_0

    const/16 v1, 0x18

    if-eq p2, v1, :cond_0

    add-int/lit8 p2, p2, 0x1

    invoke-virtual {p1, v0, p2}, Ljava/util/Calendar;->set(II)V

    :cond_0
    return-void
.end method

.method public y(Ljava/util/TimeZone;)V
    .locals 0

    iput-object p1, p0, Lc9/a;->f:Ljava/util/TimeZone;

    return-void
.end method

.method protected z(ILjava/lang/String;)I
    .locals 2

    :goto_0
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v0

    if-ge p1, v0, :cond_1

    invoke-virtual {p2, p1}, Ljava/lang/String;->charAt(I)C

    move-result v0

    const/16 v1, 0x20

    if-eq v0, v1, :cond_0

    invoke-virtual {p2, p1}, Ljava/lang/String;->charAt(I)C

    move-result v0

    const/16 v1, 0x9

    if-ne v0, v1, :cond_1

    :cond_0
    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :cond_1
    return p1
.end method
