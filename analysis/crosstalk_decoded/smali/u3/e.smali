.class public final Lu3/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lz2/a$g;

.field public static final b:Lz2/a$g;

.field public static final c:Lz2/a$a;

.field static final d:Lz2/a$a;

.field public static final e:Lcom/google/android/gms/common/api/Scope;

.field public static final f:Lcom/google/android/gms/common/api/Scope;

.field public static final g:Lz2/a;

.field public static final h:Lz2/a;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, Lz2/a$g;

    invoke-direct {v0}, Lz2/a$g;-><init>()V

    sput-object v0, Lu3/e;->a:Lz2/a$g;

    new-instance v1, Lz2/a$g;

    invoke-direct {v1}, Lz2/a$g;-><init>()V

    sput-object v1, Lu3/e;->b:Lz2/a$g;

    new-instance v2, Lu3/b;

    invoke-direct {v2}, Lu3/b;-><init>()V

    sput-object v2, Lu3/e;->c:Lz2/a$a;

    new-instance v3, Lu3/c;

    invoke-direct {v3}, Lu3/c;-><init>()V

    sput-object v3, Lu3/e;->d:Lz2/a$a;

    new-instance v4, Lcom/google/android/gms/common/api/Scope;

    const-string v5, "profile"

    invoke-direct {v4, v5}, Lcom/google/android/gms/common/api/Scope;-><init>(Ljava/lang/String;)V

    sput-object v4, Lu3/e;->e:Lcom/google/android/gms/common/api/Scope;

    new-instance v4, Lcom/google/android/gms/common/api/Scope;

    const-string v5, "email"

    invoke-direct {v4, v5}, Lcom/google/android/gms/common/api/Scope;-><init>(Ljava/lang/String;)V

    sput-object v4, Lu3/e;->f:Lcom/google/android/gms/common/api/Scope;

    new-instance v4, Lz2/a;

    const-string v5, "SignIn.API"

    invoke-direct {v4, v5, v2, v0}, Lz2/a;-><init>(Ljava/lang/String;Lz2/a$a;Lz2/a$g;)V

    sput-object v4, Lu3/e;->g:Lz2/a;

    new-instance v0, Lz2/a;

    const-string v2, "SignIn.INTERNAL_API"

    invoke-direct {v0, v2, v3, v1}, Lz2/a;-><init>(Ljava/lang/String;Lz2/a$a;Lz2/a$g;)V

    sput-object v0, Lu3/e;->h:Lz2/a;

    return-void
.end method
