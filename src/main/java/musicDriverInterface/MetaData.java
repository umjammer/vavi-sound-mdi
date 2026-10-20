package musicDriverInterface;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;


public class MetaData {

    public enum Tag {
        NumberOfSongs,

        Title,
        TitleJ,
        SubTitle,
        SubTitleJ,

        Composer,
        ComposerJ,
        Arranger,
        ArrangerJ,
        Lyricist,
        LyricistJ,
        Singer,
        SingerJ,
        Mixer,
        MixerJ,
        Artist,
        ArtistJ,
        Converter,
        ConverterJ,
        MimiCopy,
        MimiCopyJ,
        Member,
        MemberJ,

        GameTitle,
        GameTitleJ,
        GameSystem,
        GameSystemJ,
        Maker,
        MakerJ,
        Developer,
        DeveloperJ,

        DevelopeDate,
        ReleaseDate,
        Duration,

        Memo,
        Note,
        Remark,
        Lyric,
        LyricJ,

        Chip,
        Module,
        InstrumentMap,

        MailAdr,
        SNSAdr,
        WebPageURL,

        SongSrcFilename,
        SongSrcFileType,
        SongObjFilename,
        SongObjFileType,
        PcmFilename,
        BulkDataFilename,
        FlierFilename,
        MovieFilename,
        WrdFilename,

        CompilerName,
        BuildCompilerVersion,
        RequestCompilerVersion,
        DriverName,
        BuildDriverVersion,
        RequestDriverVersion,
        PreprocessorName,
        BuildPreprocessorVersion,
        RequestPreprocessorVersion,
        PlayerName,
        BuildPlayerVersion,
        RequestPlayerVersion,

        SongSrcVersion,
        SongObjVersion,

        // Embedded systems
        Artwork,

        Comments,
    }

    private final Map<Tag, List<String>> items = new HashMap<>();

    /** @return empty when not found value of the key */
    public String getFirst(Tag tag) {
        return items.containsKey(tag) ? items.get(tag).getFirst() : "";
    }

    public List<String> getAll(Tag tag) {
        return items.getOrDefault(tag, Collections.emptyList());
    }

    public void add(Tag tag, String string) {
        items.putIfAbsent(tag, new ArrayList<>());
        items.get(tag).add(string);
    }

    public void setAll(Tag tag, List<String> strings) {
        items.put(tag, strings);
    }

    public void set(Tag tag, String string) {
        if (items.containsKey(tag)) items.get(tag).clear();
        add(tag, string);
    }

    @Override
    public String toString() {
        // every tag set, by its own name; hand-written labels fell out of step with the tags
        StringJoiner sj = new StringJoiner(", ", MetaData.class.getSimpleName() + "[", "]");
        for (Tag tag : Tag.values()) {
            if (items.containsKey(tag)) sj.add(tag + "='" + items.get(tag) + "'");
        }
        return sj.toString();
    }
}
